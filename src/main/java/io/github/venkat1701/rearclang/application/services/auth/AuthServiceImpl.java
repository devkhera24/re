package io.github.venkat1701.rearclang.application.services.auth;

import io.github.venkat1701.rearclang.application.services.payment.PaymentService;
import io.github.venkat1701.rearclang.grpc.auth.*;
import io.github.venkat1701.rearclang.domain.auth.UserProfile;
import io.github.venkat1701.rearclang.domain.auth.UserDetails;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.CompletableFuture;

import org.springframework.grpc.server.service.GrpcService;
import org.springframework.security.core.context.SecurityContextHolder;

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
            String email = request.getEmail();
            String password = request.getPassword();

            // Validate input
            if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
                responseObserver.onError(
                    io.grpc.Status.INVALID_ARGUMENT
                        .withDescription("Email and password are required")
                        .asRuntimeException()
                );
                return;
            }

            // For OAuth2/Keycloak integration, we might need to authenticate with Keycloak
            // This could involve validating credentials against Keycloak or handling OAuth2 flow

            // Check if user exists and authenticate
            // This is a simplified version - in production you'd validate against Keycloak
            if (authenticateUser(email, password)) {

                // Get user profile from Keycloak (simplified - would normally fetch from Keycloak)
                UserProfile userProfile = getUserProfile(email);

                // Get custom token expiration based on user tier
                Long tokenExpiration = userTierService.getTokenExpirationForTier(userProfile.getTier());

                // Create JWT user details
                UserDetails userDetails = UserDetails.builder()
                    .email(userProfile.getEmail())
                    .name(userProfile.getName())
                    .picture(userProfile.getPicture())
                    .roles(userProfile.getRoles())
                    .tier(userProfile.getTier())
                    .build();

                // Generate tokens
                String accessToken = jwtService.generateAccessToken(userDetails, tokenExpiration);
                String refreshToken = jwtService.generateRefreshToken(email);

                // Track tokens for potential future revocation
                tokenBlacklistService.trackUserToken(email, accessToken);
                tokenBlacklistService.trackUserToken(email, refreshToken);

                // Build response
                TokenResponse response = TokenResponse.newBuilder()
                    .setAccessToken(accessToken)
                    .setRefreshToken(refreshToken)
                    .setExpiresIn(jwtService.getExpirationTime(accessToken))
                    .build();

                responseObserver.onNext(response);
                responseObserver.onCompleted();

                log.info("User logged in successfully: {}", email);

            } else {
                log.warn("Authentication failed for user: {}", email);
                responseObserver.onError(
                    io.grpc.Status.UNAUTHENTICATED
                        .withDescription("Invalid email or password")
                        .asRuntimeException()
                );
            }

        } catch (Exception e) {
            log.error("Login error: {}", e.getMessage(), e);
            responseObserver.onError(
                io.grpc.Status.INTERNAL
                    .withDescription("Login failed: " + e.getMessage())
                    .asRuntimeException()
            );
        }
    }

    @Override
    public void refreshToken(RefreshTokenRequest request, StreamObserver<TokenResponse> responseObserver) {
        try {
            String refreshToken = request.getRefreshToken();

            // Validate refresh token
            if (!jwtService.isRefreshToken(refreshToken)) {
                responseObserver.onError(
                    io.grpc.Status.INVALID_ARGUMENT
                        .withDescription("Invalid refresh token")
                        .asRuntimeException()
                );
                return;
            }

            // Check if token is blacklisted
            if (tokenBlacklistService.isTokenBlacklisted(refreshToken)) {
                responseObserver.onError(
                    io.grpc.Status.UNAUTHENTICATED
                        .withDescription("Token has been revoked")
                        .asRuntimeException()
                );
                return;
            }

            String email = jwtService.extractEmail(refreshToken);

            if (jwtService.validateToken(refreshToken, email)) {
                // Get user profile to regenerate access token
                String tier = userTierService.getUserTier(email);
                Long tokenExpiration = userTierService.getTokenExpirationForTier(tier);

                // For refresh, we need to get user details from database or cache
                // This would typically fetch from DB - simplified for example
                UserDetails userDetails = UserDetails.builder()
                    .email(email)
                    .name(getUserName(email))
                    .picture(getUserPicture(email))
                    .roles(userTierService.getUserRoles(email))
                    .tier(tier)
                    .build();

                // Generate new tokens
                String newAccessToken = jwtService.generateAccessToken(userDetails, tokenExpiration);
                String newRefreshToken = jwtService.generateRefreshToken(email);

                // Track new tokens and remove old refresh token from tracking
                tokenBlacklistService.trackUserToken(email, newAccessToken);
                tokenBlacklistService.trackUserToken(email, newRefreshToken);
                tokenBlacklistService.removeUserToken(email, refreshToken);

                // Blacklist old refresh token
                tokenBlacklistService.blacklistToken(refreshToken);

                TokenResponse response = TokenResponse.newBuilder()
                    .setAccessToken(newAccessToken)
                    .setRefreshToken(newRefreshToken)
                    .setExpiresIn(jwtService.getExpirationTime(newAccessToken))
                    .build();

                responseObserver.onNext(response);
                responseObserver.onCompleted();

                log.info("Token refreshed successfully for user: {}", email);

            } else {
                responseObserver.onError(
                    io.grpc.Status.UNAUTHENTICATED
                        .withDescription("Invalid or expired refresh token")
                        .asRuntimeException()
                );
            }

        } catch (Exception e) {
            log.error("Token refresh error: {}", e.getMessage(), e);
            responseObserver.onError(
                io.grpc.Status.INTERNAL
                    .withDescription("Token refresh failed: " + e.getMessage())
                    .asRuntimeException()
            );
        }
    }

    @Override
    public void logout(LogoutRequest request, StreamObserver<com.google.protobuf.Empty> responseObserver) {
        try {
            String token = request.getToken();

            if (token == null || token.isEmpty()) {
                responseObserver.onError(
                    io.grpc.Status.INVALID_ARGUMENT
                        .withDescription("Token is required")
                        .asRuntimeException()
                );
                return;
            }

            // Blacklist the token and remove from user tracking
            String email = jwtService.extractEmail(token);
            tokenBlacklistService.blacklistToken(token);
            tokenBlacklistService.removeUserToken(email, token);

            // Clear security context
            SecurityContextHolder.clearContext();

            responseObserver.onNext(com.google.protobuf.Empty.getDefaultInstance());
            responseObserver.onCompleted();

            log.info("User logged out successfully");

        } catch (Exception e) {
            log.error("Logout error: {}", e.getMessage(), e);
            responseObserver.onError(
                io.grpc.Status.INTERNAL
                    .withDescription("Logout failed: " + e.getMessage())
                    .asRuntimeException()
            );
        }
    }



    // Method to handle payment-based token extension
    public CompletableFuture<String> extendTokenValidityAfterPayment(String token, String paymentId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                // Verify payment through modular payment service
                PaymentService.PaymentVerificationResult paymentResult =
                    paymentService.verifyPayment(paymentId);

                if (!paymentResult.isSuccessful()) {
                    throw new RuntimeException("Payment verification failed");
                }

                // Extract user email from token
                String email = jwtService.extractEmail(token);

                // Update user tier based on payment
                String newTier = paymentService.getTierFromPayment(paymentResult);
                userTierService.updateUserTier(email, newTier);

                // Calculate additional token validity based on new tier
                Long additionalValidity = userTierService.getTokenExpirationForTier(newTier);

                // Extend token validity
                String extendedToken = jwtService.extendTokenValidity(token, additionalValidity);

                log.info("Token validity extended for user: {} to tier: {}", email, newTier);

                return extendedToken;

            } catch (Exception e) {
                log.error("Error extending token validity after payment: {}", e.getMessage(), e);
                throw new RuntimeException("Failed to extend token validity", e);
            }
        });
    }

    // Method to revoke all tokens for a user (useful for security incidents)
    public void revokeAllUserTokens(String email) {
        try {
            // Implementation for blacklisting all user tokens would go here
            // Since the method is empty in TokenBlacklistService, we'll add a simple implementation
            tokenBlacklistService.blacklistAllUserTokens(email);
            log.info("All tokens revoked for user: {}", email);
        } catch (Exception e) {
            log.error("Error revoking all tokens for user {}: {}", email, e.getMessage(), e);
            throw new RuntimeException("Failed to revoke user tokens", e);
        }
    }

    // Helper methods for authentication and user data retrieval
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

    private UserProfile getUserProfile(String email) {
        // tbf from keycloak db server
        String tier = userTierService.getUserTier(email);
        return UserProfile.builder()
            .email(email)
            .name(getUserName(email))
            .picture(getUserPicture(email))
            .roles(userTierService.getUserRoles(email))
            .tier(tier)
            .build();
    }

    private String getUserName(String email) {
        return email.split("@")[0]; // Simple default implementation for time being
    }

    private String getUserPicture(String email) {
        return ""; // default empty picture
    }
}