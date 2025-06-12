package io.github.venkat1701.rearclang.application.services.auth;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class TokenBlacklistService {
    private static final Logger log = LoggerFactory.getLogger(TokenBlacklistService.class);
    private final RedisTemplate<String, Object> redisTemplate;
    private final JwtService jwtService;

    private static final String BLACKLIST_KEY_PREFIX = "blacklist:token:";
    private static final String USER_TOKENS_KEY_PREFIX = "user:tokens:";

    public TokenBlacklistService(RedisTemplate<String, Object> redisTemplate, JwtService jwtService) {
        this.redisTemplate = redisTemplate;
        this.jwtService = jwtService;
    }

    public void blacklistToken(String token) {
        try {
            Long expirationTime = jwtService.getExpirationTime(token);

            if(expirationTime > 0) {
                this.redisTemplate.opsForValue()
                    .set(
                        BLACKLIST_KEY_PREFIX + token,
                        "blacklisted",
                        expirationTime,
                        TimeUnit.SECONDS
                    );
                log.info("Token blacklisted successfully with TTL: {} seconds", expirationTime);
            } else {
                log.info("Token already expired, skipping blacklisting");
            }
        } catch (Exception e) {
            log.error("Error blacklisting token", e);
            this.redisTemplate.opsForValue()
                .set(
                    BLACKLIST_KEY_PREFIX + token,
                    "blacklisted",
                    24,
                    TimeUnit.HOURS
                );
        }
    }

    public boolean isTokenBlacklisted(String token) {
        try {
            Boolean exists = this.redisTemplate.hasKey(BLACKLIST_KEY_PREFIX + token);
            return exists != null && exists;
        } catch(Exception e) {
            log.error("Error checking token blacklist", e);
            return false;
        }
    }

    public void removeFromBlacklist(String token) {
        try {
            redisTemplate.delete(BLACKLIST_KEY_PREFIX + token);
            log.info("Token removed from blacklist successfully");
        } catch(Exception e) {
            log.error("Error removing from blacklist", e);
        }
    }

    public void blacklistAllUserTokens(String email) {
        try {
            // Get all tokens for the user
            String userTokensKey = USER_TOKENS_KEY_PREFIX + email;
            Set<Object> userTokens = redisTemplate.opsForSet().members(userTokensKey);

            if (userTokens != null && !userTokens.isEmpty()) {
                for (Object tokenObj : userTokens) {
                    String token = tokenObj.toString();
                    blacklistToken(token);
                }

                redisTemplate.delete(userTokensKey);

                log.info("Blacklisted {} tokens for user: {}", userTokens.size(), email);
            } else {
                log.info("No active tokens found for user: {}", email);
            }
        } catch (Exception e) {
            log.error("Error blacklisting all tokens for user {}: {}", email, e.getMessage(), e);
            throw new RuntimeException("Failed to blacklist all user tokens", e);
        }
    }

    public void trackUserToken(String email, String token) {
        try {
            String userTokensKey = USER_TOKENS_KEY_PREFIX + email;
            Long expirationTime = jwtService.getExpirationTime(token);

            redisTemplate.opsForSet().add(userTokensKey, token);

            redisTemplate.expire(userTokensKey, expirationTime, TimeUnit.SECONDS);

            log.debug("Tracking token for user: {}", email);
        } catch (Exception e) {
            log.error("Error tracking user token for {}: {}", email, e.getMessage());
        }
    }

    public void removeUserToken(String email, String token) {
        try {
            String userTokensKey = USER_TOKENS_KEY_PREFIX + email;
            redisTemplate.opsForSet().remove(userTokensKey, token);
            log.debug("Removed token from user tracking: {}", email);
        } catch (Exception e) {
            log.error("Error removing user token for {}: {}", email, e.getMessage());
        }
    }
}