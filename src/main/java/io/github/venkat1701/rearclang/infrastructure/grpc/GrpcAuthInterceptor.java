package io.github.venkat1701.rearclang.infrastructure.grpc;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import io.github.venkat1701.rearclang.application.services.auth.JwtService;
import io.github.venkat1701.rearclang.application.services.auth.TokenBlacklistService;
import io.github.venkat1701.rearclang.infrastructure.security.JwtUserPrincipal;
import io.grpc.Metadata;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.Status;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class GrpcAuthInterceptor implements ServerInterceptor {

    private final JwtService jwtService;
    private final TokenBlacklistService tokenBlacklistService;

    private static final Metadata.Key<String> AUTHORIZATION_HEADER = Metadata.Key.of("authorization", Metadata.ASCII_STRING_MARSHALLER);
    private static final String BEARER_PREFIX = "Bearer ";
    private static final List<String> PUBLIC_METHODS = List.of("rearclang.AuthService/Login", "rearclang.AuthService/RefreshToken");

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {

        String fullMethodName = call.getMethodDescriptor()
            .getFullMethodName();
        if (isPublicMethod(fullMethodName)) {
            log.debug("Skipping authentication for public method: {}", fullMethodName);
            return next.startCall(call, headers);
        }

        try {
            String token = extractToken(headers);

            if (token == null) {
                log.warn("No authorization token found for method: {}", fullMethodName);
                call.close(Status.UNAUTHENTICATED.withDescription("Authorization token required"), new Metadata());
                return new ServerCall.Listener<ReqT>() {
                };
            }

            if (!isValidToken(token)) {
                log.warn("Invalid token for method: {}", fullMethodName);
                call.close(Status.UNAUTHENTICATED.withDescription("Invalid or expired token"), new Metadata());
                return new ServerCall.Listener<ReqT>() {
                };
            }
            setAuthenticationContext(token);
            log.debug("Authentication successful for method: {}", fullMethodName);

            return next.startCall(call, headers);

        } catch (Exception e) {
            log.error("Authentication error in gRPC interceptor for method {}: {}", fullMethodName, e.getMessage());
            call.close(Status.INTERNAL.withDescription("Authentication error"), new Metadata());
            return new ServerCall.Listener<ReqT>() {
            };
        }
    }

    private boolean isPublicMethod(String fullMethodName) {
        return PUBLIC_METHODS.contains(fullMethodName);
    }

    private String extractToken(Metadata headers) {
        String authHeader = headers.get(AUTHORIZATION_HEADER);

        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            return authHeader.substring(BEARER_PREFIX.length())
                .trim();
        }

        return null;
    }

    private boolean isValidToken(String token) {
        try {
            if (!jwtService.isValidTokenFormat(token)) {
                log.debug("Invalid token format");
                return false;
            }
            if (tokenBlacklistService.isTokenBlacklisted(token)) {
                log.debug("Token is blacklisted");
                return false;
            }
            if (jwtService.isTokenExpired(token)) {
                log.debug("Token is expired");
                return false;
            }
            if (!jwtService.isAccessToken(token)) {
                log.debug("Token is not an access token");
                return false;
            }

            return true;
        } catch (Exception e) {
            log.debug("Token validation failed: {}", e.getMessage());
            return false;
        }
    }

    private void setAuthenticationContext(String token) {
        try {
            String email = jwtService.extractEmail(token);

            if (email != null && jwtService.validateToken(token, email)) {
                List<String> roles = jwtService.extractRoles(token);
                List<SimpleGrantedAuthority> authorities = roles.stream()
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
                    .collect(Collectors.toList());

                JwtUserPrincipal principal = JwtUserPrincipal.builder()
                    .email(email)
                    .name(jwtService.extractName(token))
                    .tier(jwtService.extractTier(token))
                    .roles(roles)
                    .build();

                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(principal, null, authorities);

                SecurityContextHolder.getContext()
                    .setAuthentication(authToken);

                log.debug("gRPC authentication successful for user: {}", email);
            }
        } catch (Exception e) {
            log.error("Error setting authentication context: {}", e.getMessage());
            throw new RuntimeException("Authentication failed", e);
        }
    }
}