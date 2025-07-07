package io.github.venkat1701.rearclang.infrastructure.security;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import io.github.venkat1701.rearclang.application.services.auth.JwtService;
import io.github.venkat1701.rearclang.application.services.auth.TokenBlacklistService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final TokenBlacklistService tokenBlacklistService;

    private static final String TOKEN_PREFIX = "Bearer ";
    private static final String HEADER_STRING = "Authorization";

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain)
        throws ServletException, IOException {
        try {
            String token = extractTokenFromRequest(request);
            if (token != null && isValidToken(token)) {
                authenticateUser(token, request);
            }
        } catch (Exception e) {
            log.error("Cannot set user authentication: {}", e.getMessage());
            SecurityContextHolder.clearContext();
        }

        filterChain.doFilter(request, response);
    }

    private String extractTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader(HEADER_STRING);
        if (bearerToken != null && bearerToken.startsWith(TOKEN_PREFIX)) {
            return bearerToken.substring(TOKEN_PREFIX.length())
                .trim();
        }

        return null;
    }

    private boolean isValidToken(String token) {
        try {
            if (!jwtService.isValidTokenFormat(token)) {
                return false;
            }

            if (tokenBlacklistService.isTokenBlacklisted(token)) {
                log.debug("Token {} is blacklisted", token);
                return false;
            }

            if (jwtService.isTokenExpired(token)) {
                log.debug("Token {} is expired", token);
                return false;
            }

            if (!jwtService.isAccessToken(token)) {
                log.debug("Token {} is not accessible", token);
                return false;
            }

            return true;
        } catch (Exception e) {
            log.error("Cannot parse token: {}", e.getMessage());
            return false;
        }
    }

    private void authenticateUser(String token, HttpServletRequest request) {
        try {
            String email = jwtService.extractEmail(token);
            if (email != null && SecurityContextHolder.getContext()
                .getAuthentication() == null) {
                if (jwtService.validateToken(token, email)) {
                    List<String> roles = jwtService.extractRoles(token);
                    List<SimpleGrantedAuthority> authorities = roles.stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase()))
                        .toList();

                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, token, authorities);
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    JwtUserPrincipal principal = JwtUserPrincipal.builder()
                        .email(email)
                        .name(jwtService.extractName(token))
                        .tier(jwtService.extractTier(token))
                        .roles(roles)
                        .build();

                    authentication = new UsernamePasswordAuthenticationToken(principal, null, authorities);
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext()
                        .setAuthentication(authentication);

                    log.debug("Successfully authenticated user: {}", email);

                }
            }
        } catch (Exception e) {
            log.error("Error authenticating user: {}", e.getMessage());
        }
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return path.startsWith("/actuator/health") || path.startsWith("/actuator/info") || path.startsWith("/oauth2/") || path.startsWith("/login/") ||
            path.startsWith("/swagger-ui/") || path.startsWith("/v3/api-docs/");
    }
}
