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
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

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
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateAccessToken(UserDetails userDetails, Long customExpiration) {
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
        Map<String, Object> claims = new HashMap<>();
        claims.put("type", "refresh");
        return createToken(claims, email, refreshTokenExpiration);
    }

    private String createToken(Map<String, Object> claims, String subject, Long expiration) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration*1000);
        return Jwts.builder()
            .setClaims(claims)
            .setSubject(subject)
            .setIssuedAt(now)
            .setExpiration(expiryDate)
            .signWith(getSigningKey(), SignatureAlgorithm.HS256)
            .compact();
    }

    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public List<String> extractRoles(String token) {
        Claims claims = extractAllClaims(token);
        return (List<String>) claims.get("roles");
    }

    public String extractTokenType(String token) {
        Claims claims = extractAllClaims(token);
        return (String) claims.get("type");
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
            .setSigningKey(getSigningKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
    }

    public Boolean isTokenExpired(String token) {
        try{
            return extractExpiration(token).before(new Date());
        } catch(ExpiredJwtException e) {
            return true;
        }
    }

    public Boolean validateToken(String token, String email) {
        try {
            final String tokenEmail = extractEmail(token);
            return (tokenEmail.equals(email) && !isTokenExpired(token));
        } catch(JwtException | IllegalArgumentException e) {
            System.out.println("Invalid JWT TOKEN");
            return false;
        }
    }

    public Boolean isAccessToken(String token) {
        try {
            String tokenType = extractTokenType(token);
            return "access".equals(tokenType);
        } catch(Exception e) {
            return false;
        }
    }

    public Boolean isRefreshToken(String token) {
        try {
            String tokenType = extractTokenType(token);
            return "refresh".equals(tokenType);
        } catch(Exception e) {
            return false;
        }
    }

    public Long getExpirationTime(String token) {
        Date expiration = extractExpiration(token);
        Date now = new Date();
        return (expiration.getTime() - now.getTime()) / 1000;
    }

    public String extendTokenValidity(String token, Long additionalSeconds) {
        try {
            Claims claims = extractAllClaims(token);
            Date currentExpiration = claims.getExpiration();
            Date newExpiration = new Date(currentExpiration.getTime() + additionalSeconds * 1000);

            return Jwts.builder()
                .setClaims(claims)
                .setExpiration(newExpiration)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
        } catch(Exception e) {
            throw new RuntimeException("Failed to extend token", e);
        }
    }
}
