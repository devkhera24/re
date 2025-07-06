package io.github.venkat1701.rearclang.application.services.auth;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;


import io.github.venkat1701.rearclang.domain.auth.UserProfile;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class KeycloakService {

    @Value("${keycloak.auth-server-url")
    private String keycloakServerUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.resource}")
    private String clientId;

    @Value("${keycloak.credentials.secret}")
    private String clientSecret;

    private final UserTierService userTierService;

    public UserProfile extractUserProfile(OAuth2User oAuth2User) {
        try {
            String email = getAttribute(oAuth2User, "email");
            String name = getAttribute(oAuth2User, "name");
            String picture = getAttribute(oAuth2User, "picture");

            String provider = determineProvider(oAuth2User);
            log.info("Processing OAuth2 user from provider: {}", provider);

            if(email == null || email.isEmpty()) {
                throw new RuntimeException("Email is required for user profile");
            }
            List<String> roles = extractUserRoles(oAuth2User, provider);
            String tier = this.userTierService.getUserTier(email);

            return UserProfile.builder()
                .email(email)
                .name(name != null && !name.isEmpty() ? name : extractNameFromEmail(email))
                .picture(picture)
                .roles(roles)
                .tier(tier)
                .build();
        } catch(Exception e) {
            log.error("Failed to extract user profile: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to extract user profile", e);
        }
    }

    private String determineProvider(OAuth2User oAuth2User) {
        if(oAuth2User.getAttributes().containsKey("sub") &&
        oAuth2User.getAttributes().containsKey("iss") && oAuth2User.getAttributes().get("iss").toString().contains("accounts.google.com")) {
            return "google";
        }

        if (oAuth2User.getAttributes().containsKey("realm_access") ||
            oAuth2User.getAttributes().containsKey("preferred_username")) {
            return "keycloak";
        }

        return "external";
    }

    private String getAttribute(OAuth2User oAuth2User, String attribute) {
        Object attributeValue = oAuth2User.getAttributes().get(attribute);
        return attributeValue == null ? "" : attributeValue.toString();
    }

    @SuppressWarnings("unchecked")
    private List<String> extractUserRoles(OAuth2User oAuth2User, String provider) {
        try {
            if("google".equals(provider)) {
                return List.of("USER");
            }

            // keycloak or external provider roles
            Map<String, Object> realmAccess = (Map<String, Object>) oAuth2User.getAttributes().get("realm_access");
            if(realmAccess != null && realmAccess.containsKey("roles")) {
                List<String> roles = (List<String>) realmAccess.get("roles");
                return roles.stream()
                    .filter(role -> !isKeycloakSystemRole(role))
                    .collect(Collectors.toList());
            }

            // resolving to resource_access if realm_access is unavailable
            Map<String, Object> resourceAccess = (Map<String, Object>) oAuth2User.getAttributes().get("resource_access");
            if(resourceAccess != null && resourceAccess.containsKey(clientId)) {
                Map<String, Object> clientAccess = (Map<String, Object>) resourceAccess.get(clientId);
                if(clientAccess != null && clientAccess.containsKey("roles")) {
                    List<String> roles = (List<String>) clientAccess.get("roles");
                    return roles.stream()
                        .filter(role -> !isKeycloakSystemRole(role))
                        .collect(Collectors.toList());
                }
            }

            return List.of("USER");
        } catch(Exception e) {
            log.warn("Could not extract user roles: {}", e.getMessage(), e);
            return List.of("USER");
        }
    }

    private boolean isKeycloakSystemRole(String role) {
        Set<String> systemRoles = Set.of(
            "offline_access",
            "uma_authorization",
            "default-roles-" + realm,
            "account",
            "manage-account",
            "manage-account-links",
            "view-profile"
        );
        return systemRoles.contains(role);
    }

    public List<String> getUserRolesFromKeyCloak(String userId) {
        if(userId == null || userId.isEmpty()) {
            log.warn("User ID is null or empty");
            return List.of("USER");
        }
        try(Keycloak keycloak = createKeycloakAdminClient()) {
            UserRepresentation user = keycloak.realm(realm)
                .users()
                .get(userId)
                .toRepresentation();

            return keycloak.realm(realm)
                .users()
                .get(userId)
                .roles()
                .realmLevel()
                .listAll()
                .stream()
                .map(role -> role.getName())
                .filter(role -> !isKeycloakSystemRole(role))
                .collect(Collectors.toList());
        } catch(Exception e) {
            log.error("Error fetching user roles from Keycloak for user {}: {}", userId, e.getMessage());
            return Arrays.asList("USER");
        }
    }

    public boolean validateUserWithKeycloak(String email, String password) {
        if(email == null || email.isEmpty() || password == null || password.isEmpty()) {
            return false;
        }

        try {
            Keycloak userKeycloak = KeycloakBuilder.builder()
                .serverUrl(keycloakServerUrl)
                .realm(realm)
                .clientId(clientId)
                .clientSecret(clientSecret)
                .username(email)
                .password(password)
                .grantType("password")
                .build();

            String token = userKeycloak.tokenManager().getAccessTokenString();
            return token != null && !token.isEmpty();
        } catch(Exception e) {
            log.warn("Failed to validate user credentials with Keycloak: {}", e.getMessage());
            return false;
        }
    }

    public UserRepresentation getUserFromKeycloak(String email) {
        if(email == null || email.isEmpty()) {
            return null;
        }
        try(Keycloak keycloak = createKeycloakAdminClient()) {
            List<UserRepresentation> users = keycloak.realm(realm)
                .users()
                .search(email, 0, 1);

            return users.isEmpty() ? null : users.get(0);
        } catch(Exception e) {
            log.error("Error fetching user from Keycloak: {}", e.getMessage());
            return null;
        }
    }

    private String extractNameFromEmail(String email) {
        if (email == null || !email.contains("@")) {
            return "User";
        }
        return email.split("@")[0];
    }

    private Keycloak createKeycloakAdminClient() {
        return KeycloakBuilder.builder()
            .serverUrl(keycloakServerUrl)
            .realm(realm)
            .clientId(clientId)
            .clientSecret(clientSecret)
            .grantType("client_credentials")
            .build();
    }

    public KeycloakService(UserTierService userTierService) {
        this.userTierService = userTierService;
    }
}
