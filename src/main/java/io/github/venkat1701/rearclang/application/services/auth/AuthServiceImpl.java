package io.github.venkat1701.rearclang.application.services.auth;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.grpc.server.service.GrpcService;
import org.springframework.security.core.context.SecurityContextHolder;

import io.github.venkat1701.rearclang.application.services.payment.PaymentService;
import io.github.venkat1701.rearclang.domain.auth.UserDetails;
import io.github.venkat1701.rearclang.domain.auth.UserProfile;
import io.github.venkat1701.rearclang.grpc.auth.AuthServiceGrpc;
import io.github.venkat1701.rearclang.grpc.auth.LoginRequest;
import io.github.venkat1701.rearclang.grpc.auth.LogoutRequest;
import io.github.venkat1701.rearclang.grpc.auth.RefreshTokenRequest;
import io.github.venkat1701.rearclang.grpc.auth.TokenResponse;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@GrpcService
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl extends AuthServiceGrpc.AuthServiceImplBase {

    private final JwtService jwtService;
    private final KeycloakService keycloakService;
    private final TokenBlacklistService tokenBlacklistService;
    private final UserTierService userTierService;
    private final PaymentService paymentService;

    @Override
    public void login(LoginRequest request, StreamObserver<TokenResponse> responseObserver) {
        try {
            if (!isValidLoginRequest(request)) {
                responseObserver.onError(Status.INVALID_ARGUMENT.withDescription("Email and Password are required")
                    .asRuntimeException());
                return;
            }
            String email = request.getEmail()
                .trim()
                .toLowerCase();
            String password = request.getPassword();

            if (keycloakService.validateUserWithKeycloak(email, password)) {
                UserProfile userProfile = getUserProfileFromKeycloak(email);
                if (userProfile == null) {
                    responseObserver.onError(Status.NOT_FOUND.withDescription("User profile not found")
                        .asRuntimeException());
                    return;
                }
                TokenResponse response = generateTokensForUser(userProfile);
                responseObserver.onNext(response);
                responseObserver.onCompleted();
                log.info("User logged in successfully: {}", email);
            } else {
                log.warn("Authentication failed for user: {}", email);
                responseObserver.onError(io.grpc.Status.UNAUTHENTICATED.withDescription("Invalid email or password")
                    .asRuntimeException());
            }
        } catch (Exception e) {
            log.error("Login error: {}", e.getMessage(), e);
            responseObserver.onError(io.grpc.Status.INTERNAL.withDescription("Login failed: " + e.getMessage())
                .asRuntimeException());
        }
    }

    @Override
    public void refreshToken(RefreshTokenRequest request, StreamObserver<TokenResponse> responseObserver) {
        try {
            String refreshToken = request.getRefreshToken();
            if (!isValidRefreshTokenRequest(refreshToken)) {
                responseObserver.onError(Status.INVALID_ARGUMENT.withDescription("Invalid Refresh Token")
                    .asRuntimeException());
                return;
            }
            if (tokenBlacklistService.isTokenBlacklisted(refreshToken)) {
                responseObserver.onError(io.grpc.Status.UNAUTHENTICATED.withDescription("Token has been revoked")
                    .asRuntimeException());
                return;
            }

            String email = jwtService.extractEmail(refreshToken);

            if (jwtService.validateToken(refreshToken, email)) {
                UserProfile userProfile = getUserProfileFromDatabase(email);
                if (userProfile == null) {
                    responseObserver.onError(Status.NOT_FOUND.withDescription("User not found")
                        .asRuntimeException());
                    return;
                }

                TokenResponse tokenResponse = generateTokensForUser(userProfile);
                tokenBlacklistService.blacklistToken(refreshToken);
                tokenBlacklistService.removeUserToken(email, refreshToken);

                responseObserver.onNext(tokenResponse);
                responseObserver.onCompleted();
                log.info("Token refreshed successfully: {}", email);
            } else {
                responseObserver.onError(io.grpc.Status.UNAUTHENTICATED.withDescription("Invalid or expired refresh token")
                    .asRuntimeException());
            }
        } catch (Exception e) {
            log.error("Token refresh error: {}", e.getMessage(), e);
            responseObserver.onError(io.grpc.Status.INTERNAL.withDescription("Token refresh failed: " + e.getMessage())
                .asRuntimeException());
        }
    }

    @Override
    public void logout(LogoutRequest request, StreamObserver<com.google.protobuf.Empty> responseObserver) {
        try {
            String token = request.getToken();

            if (token == null || token.isEmpty()) {
                responseObserver.onError(io.grpc.Status.INVALID_ARGUMENT.withDescription("Token is required")
                    .asRuntimeException());
                return;
            }
            String email = jwtService.extractEmail(token);
            tokenBlacklistService.blacklistToken(token);
            tokenBlacklistService.removeUserToken(email, token);
            SecurityContextHolder.clearContext();
            responseObserver.onNext(com.google.protobuf.Empty.getDefaultInstance());
            responseObserver.onCompleted();
            log.info("User logged out successfully");

        } catch (Exception e) {
            log.error("Logout error: {}", e.getMessage(), e);
            responseObserver.onError(io.grpc.Status.INTERNAL.withDescription("Logout failed: " + e.getMessage())
                .asRuntimeException());
        }
    }

    public CompletableFuture<String> extendTokenValidityAfterPayment(String token, String paymentId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                if (token == null || token.trim()
                    .isEmpty() || paymentId == null || paymentId.trim()
                    .isEmpty()) {
                    throw new IllegalArgumentException("Token and payment ids are required");
                }
                PaymentService.PaymentVerificationResult paymentResult = paymentService.verifyPayment(paymentId);
                if (!paymentResult.isSuccessful()) {
                    throw new RuntimeException("Payment verification failed: " + paymentResult.getErrorMessage());
                }
                String email = jwtService.extractEmail(token);
                String newTier = paymentService.getTierFromPayment(paymentResult);
                userTierService.updateUserTier(email, newTier);
                Long additionalValidity = userTierService.getTokenExpirationForTier(newTier);
                String extendedToken = jwtService.extendTokenValidity(token, additionalValidity);
                tokenBlacklistService.trackUserToken(email, extendedToken);
                log.info("Token validity extended for user: {} to tier: {} for payment: {}", email, newTier, paymentId);
                return extendedToken;

            } catch (Exception e) {
                log.error("Error extending token validity after payment: {}", e.getMessage(), e);
                throw new RuntimeException("Failed to extend token validity", e);
            }
        });
    }

    public void revokeAllUserTokens(String email) {
        try {
            if (email == null || email.trim()
                .isEmpty()) {
                throw new IllegalArgumentException("Email is required");
            }
            tokenBlacklistService.blacklistAllUserTokens(email.trim()
                .toLowerCase());
            log.info("All tokens revoked for user: {}", email);
        } catch (Exception e) {
            log.error("Error revoking all tokens for user {}: {}", email, e.getMessage(), e);
            throw new RuntimeException("Failed to revoke user tokens", e);
        }
    }

    private boolean isValidLoginRequest(LoginRequest request) {
        return request != null && request.getEmail() != null && !request.getEmail()
            .trim()
            .isEmpty() && request.getPassword() != null && !request.getPassword()
            .isEmpty() && isValidEmail(request.getEmail());
    }

    private boolean authenticateUser(String email, String password) {
        // In a real implementation, this would validate against Keycloak
        // For now, we'll implement a basic check or delegate to KeycloakService
        try {
            // This would typically involve making a call to Keycloak's token endpoint
            // or using Keycloak Admin API to validate credentials
            return email != null && !email.isEmpty() && password != null && !password.isEmpty();
        } catch (Exception e) {
            log.error("Error authenticating user: {}", e.getMessage());
            return false;
        }
    }

    private boolean isValidRefreshTokenRequest(String refreshToken) {
        return refreshToken != null && !refreshToken.trim()
            .isEmpty() && jwtService.isRefreshToken(refreshToken);
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.length() > 3;
    }

    private String getUserName(String email) {
        return email.split("@")[0];
    }

    private String getUserPicture(String email) {
        return "";
    }

    private TokenResponse generateTokensForUser(UserProfile userProfile) {
        Long tokenExpiration = userTierService.getTokenExpirationForTier(userProfile.getTier());

        UserDetails userDetails = UserDetails.builder()
            .email(userProfile.getEmail())
            .name(userProfile.getName())
            .picture(userProfile.getPicture())
            .roles(userProfile.getRoles())
            .tier(userProfile.getTier())
            .build();

        String accessToken = jwtService.generateAccessToken(userDetails, tokenExpiration);
        String refreshToken = jwtService.generateRefreshToken(userProfile.getEmail());

        tokenBlacklistService.trackUserToken(userProfile.getEmail(), accessToken);
        tokenBlacklistService.trackUserToken(userProfile.getEmail(), refreshToken);

        return TokenResponse.newBuilder()
            .setAccessToken(accessToken)
            .setRefreshToken(refreshToken)
            .setExpiresIn(jwtService.getExpirationTime(accessToken))
            .build();
    }

    private UserProfile getUserProfileFromKeycloak(String email) {
        UserRepresentation keycloakUser = keycloakService.getUserFromKeycloak(email);
        if (keycloakUser == null) {
            return null;
        }

        String tier = userTierService.getUserTier(email);
        List<String> roles = userTierService.getUserRoles(email);

        return UserProfile.builder()
            .email(email)
            .name(keycloakUser.getFirstName())
            .picture("")
            .roles(roles)
            .tier(tier)
            .build();
    }

    private UserProfile getUserProfileFromDatabase(String email) {
        String tier = userTierService.getUserTier(email);
        List<String> roles = userTierService.getUserRoles(email);

        return UserProfile.builder()
            .email(email)
            .name(extractNameFromEmail(email))
            .picture("")
            .roles(roles)
            .tier(tier)
            .build();
    }

    private String extractNameFromEmail(String email) {
        if (email == null || !email.contains("@")) {
            return "User";
        }
        return email.split("@")[0];
    }
}