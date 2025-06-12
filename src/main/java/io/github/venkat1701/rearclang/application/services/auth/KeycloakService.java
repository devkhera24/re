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

            List<String> roles = extractUserRoles(oAuth2User);
            String tier = this.userTierService.getUserTier(email);

            return UserProfile.builder()
                .email(email)
                .name(name)
                .picture(picture)
                .roles(roles)
                .tier(tier)
                .build();
        } catch(Exception e) {
            throw new RuntimeException("Failed to extract user profile", e);
        }
    }

    private String getAttribute(OAuth2User oAuth2User, String attribute) {
        Object attributeValue = oAuth2User.getAttributes().get(attribute);
        return attributeValue == null ? "" : attributeValue.toString();
    }

    private List<String> extractUserRoles(OAuth2User oAuth2User) {
        try {
            Map<String, Object> realmAccess = (Map<String, Object>) oAuth2User.getAttributes().get("realm_access");
            if(realmAccess != null && realmAccess.containsKey("roles")) {
                List<String> roles = (List<String>) realmAccess.get("roles");
                return roles.stream()
                    .filter(role -> !isKeycloakSystemRole(role))
                    .collect(Collectors.toList());
            }

            return Arrays.asList("USER");
        } catch(Exception e) {
            System.out.println("Could not extract user roles");
            return Arrays.asList("USER");
        }
    }

    private boolean isKeycloakSystemRole(String role) {
        Set<String> systemRoles = Set.of(
            "offline_access",
            "uma_authorization",
            "default-roles-"+realm
        );
        return systemRoles.contains(role);
    }

    public List<String> getUserRolesFromKeyCloak(String userId) {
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
            System.out.println("Error fetching useer roles from the Keycloak");
            return Arrays.asList("USER");
        }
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
