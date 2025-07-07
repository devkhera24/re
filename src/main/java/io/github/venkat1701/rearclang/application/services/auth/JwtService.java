package io.github.venkat1701.rearclang.application.services.auth;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.github.venkat1701.rearclang.domain.auth.UserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.access-token.expiration}")
    private Long accessTokenExpiration;

    @Value("${jwt.refresh-token.expiration}")
    private Long refreshTokenExpiration;

    private SecretKey getSigningKey() {
        byte[] keyBytes = secret.getBytes();
        if (keyBytes.length < 32) {
            throw new IllegalArgumentException("Secret key must be at least 32 bytes");
        }
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateAccessToken(UserDetails userDetails, Long customExpiration) {
        if (userDetails == null || userDetails.getEmail() == null) {
            throw new IllegalArgumentException("User details cannot be null");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("roles", userDetails.getRoles());
        claims.put("email", userDetails.getEmail());
        claims.put("name", userDetails.getName());
        claims.put("picture", userDetails.getPicture());
        claims.put("tier", userDetails.getTier());
        claims.put("type", "access");

        Long expiration = customExpiration != null ? customExpiration : accessTokenExpiration;
        return createToken(claims, userDetails.getEmail(), expiration);
    }

    public String generateRefreshToken(String email) {
        if (email == null || email.trim()
            .isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty for refresh token");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("type", "refresh");
        return createToken(claims, email.trim()
            .toLowerCase(), refreshTokenExpiration);
    }

    private String createToken(Map<String, Object> claims, String subject, Long expiration) {
        if (expiration == null || expiration <= 0) {
            throw new IllegalArgumentException("Expiration time must be greater than zero");
        }
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration * 1000);
        return Jwts.builder()
            .setClaims(claims)
            .setSubject(subject)
            .setIssuedAt(now)
            .setIssuer("rearc-platform")
            .setExpiration(expiryDate)
            .signWith(getSigningKey(), SignatureAlgorithm.HS256)
            .compact();
    }

    public String extractEmail(String token) {
        if (token == null || token.trim()
            .isEmpty()) {
            throw new IllegalArgumentException("Token cannot be null or empty");
        }
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public List<String> extractRoles(String token) {
        Claims claims = extractAllClaims(token);
        Object roles = claims.get("roles");
        if (roles instanceof List) {
            return (List<String>) roles;
        }
        return List.of("USER");
    }

    public String extractTier(String token) {
        Claims claims = extractAllClaims(token);
        Object tier = claims.get("tier");
        return tier != null ? tier.toString() : "free";
    }

    public String extractName(String token) {
        Claims claims = extractAllClaims(token);
        Object name = claims.get("name");
        return name != null ? name.toString() : "";
    }

    public String extractTokenType(String token) {
        try {
            Claims claims = extractAllClaims(token);
            Object type = claims.get("type");
            return type != null ? type.toString() : "access";
        } catch (Exception e) {
            log.warn("Error extracting token type: {}", e.getMessage());
            return "access";
        }
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        try {
            return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        } catch (SecurityException | MalformedJwtException e) {
            log.error("Invalid JWT signature or malformed token: {}", e.getMessage());
            throw new JwtException("Invalid JWT signature", e);
        } catch (ExpiredJwtException e) {
            log.warn("JWT token is expired: {}", e.getMessage());
            throw e;
        } catch (UnsupportedJwtException e) {
            log.error("JWT token is unsupported: {}", e.getMessage());
            throw new JwtException("Unsupported JWT token", e);
        } catch (IllegalArgumentException e) {
            log.error("JWT claims string is empty: {}", e.getMessage());
            throw new JwtException("JWT claims string is empty", e);
        }
    }

    public Boolean isTokenExpired(String token) {
        try {
            return extractExpiration(token).before(new Date());
        } catch (ExpiredJwtException e) {
            return true;
        } catch (Exception e) {
            log.warn("Error checking token expiration: {}", e.getMessage());
            return true;
        }
    }

    public Boolean validateToken(String token, String email) {
        if (token == null || token.trim()
            .isEmpty() || email == null || email.trim()
            .isEmpty()) {
            log.warn("Token or email is null/empty");
            return false;
        }

        try {
            final String tokenEmail = extractEmail(token);
            return (tokenEmail.equalsIgnoreCase(email.trim()) && !isTokenExpired(token));
        } catch (JwtException | IllegalArgumentException e) {
            log.warn("Invalid JWT token for email {}: {}", email, e.getMessage());
            return false;
        }
    }

    public Boolean isAccessToken(String token) {
        try {
            String tokenType = extractTokenType(token);
            return "access".equals(tokenType);
        } catch (Exception e) {
            log.warn("Error checking if token is access token: {}", e.getMessage());
            return false;
        }
    }

    public Boolean isRefreshToken(String token) {
        try {
            String tokenType = extractTokenType(token);
            return "refresh".equals(tokenType);
        } catch (Exception e) {
            log.warn("Error checking if token is refresh token: {}", e.getMessage());
            return false;
        }
    }

    public Long getExpirationTime(String token) {
        try {
            Date expiration = extractExpiration(token);
            Date now = new Date();
            long timeLeft = (expiration.getTime() - now.getTime()) / 1000;
            return Math.max(0, timeLeft);
        } catch (Exception e) {
            log.warn("Error getting expiration time: {}", e.getMessage());
            return 0L;
        }
    }

    public String extendTokenValidity(String token, Long additionalSeconds) {
        if (token == null || token.trim()
            .isEmpty()) {
            throw new IllegalArgumentException("Token cannot be null or empty");
        }

        if (additionalSeconds == null || additionalSeconds <= 0) {
            throw new IllegalArgumentException("Additional seconds must be positive");
        }

        try {
            Claims claims = extractAllClaims(token);
            Date currentExpiration = claims.getExpiration();
            Date newExpiration = new Date(currentExpiration.getTime() + additionalSeconds * 1000);
            if (newExpiration.before(new Date())) {
                throw new IllegalArgumentException("New expiration date must be in the future");
            }

            return Jwts.builder()
                .setClaims(claims)
                .setExpiration(newExpiration)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
        } catch (Exception e) {
            log.error("Failed to extend token validity: {}", e.getMessage());
            throw new RuntimeException("Failed to extend token", e);
        }
    }

    public boolean isValidTokenFormat(String token) {
        if (token == null || token.trim()
            .isEmpty()) {
            return false;
        }
        String[] parts = token.split("\\.");
        return parts.length == 3;
    }
}
