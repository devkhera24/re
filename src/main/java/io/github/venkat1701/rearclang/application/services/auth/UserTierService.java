package io.github.venkat1701.rearclang.application.services.auth;

import static io.github.venkat1701.rearclang.domain.auth.UserTier.ENTERPRISE;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import io.github.venkat1701.rearclang.domain.auth.TierInfo;
import io.github.venkat1701.rearclang.domain.auth.UserTier;
import lombok.extern.slf4j.Slf4j;

@Service
public class UserTierService {
    private static final Logger log = LoggerFactory.getLogger(UserTierService.class);
    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${user-tiers.free.token-validity}")
    private Long freeTokenValidity;

    @Value("${user-tiers.premium.token-validity}")
    private Long premiumTokenValidity;

    @Value("${user-tiers.enterprise.token-validity}")
    private Long enterpriseTokenValidity;

    private static final String USER_TIER_KEY_PREFIX = "user:tier:";
    private static final String USER_ROLES_KEY_PREFIX = "user:roles:";


    public String getUserTier(String email) {
        try {
            String tier = (String) redisTemplate.opsForValue()
                .get(USER_TIER_KEY_PREFIX + email);
            return tier != null ? tier : UserTier.FREE.getValue();
        } catch (Exception e) {
            log.warn("Error fetching user tier from Redis for {}, defaulting to FREE: {}", email, e.getMessage());
            return UserTier.FREE.getValue();
        }
    }

    public void updateUserTier(String email, String tier) {
        try {
            UserTier userTier = UserTier.fromString(tier);
            redisTemplate.opsForValue()
                .set(USER_TIER_KEY_PREFIX + email, userTier.getValue(), 30, // Cache for 30 days
                    TimeUnit.DAYS);
            log.info("Updated user tier for {}: {}", email, userTier.getValue());
        } catch (Exception e) {
            log.error("Error updating user tier in Redis for {}: {}", email, e.getMessage());
            throw new RuntimeException("Failed to update user tier", e);
        }
    }

    public Long getTokenExpirationForTier(String tier) {
        UserTier userTier = UserTier.fromString(tier);

        switch (userTier) {
            case PREMIUM:
                return premiumTokenValidity;
            case ENTERPRISE:
                return enterpriseTokenValidity;
            case FREE:
            default:
                return freeTokenValidity;
        }
    }

    public List<String> getUserRoles(String email) {
        try {
            @SuppressWarnings("unchecked") List<String> roles = (List<String>) redisTemplate.opsForValue()
                .get(USER_ROLES_KEY_PREFIX + email);

            if (roles != null && !roles.isEmpty()) {
                return roles;
            }

            String tier = getUserTier(email);
            return getDefaultRolesForTier(tier);

        } catch (Exception e) {
            log.warn("Error fetching user roles from Redis for {}, using default: {}", email, e.getMessage());
            return Arrays.asList("USER");
        }
    }

    public void updateUserRoles(String email, List<String> roles) {
        try {
            redisTemplate.opsForValue()
                .set(USER_ROLES_KEY_PREFIX + email, roles, 30, TimeUnit.DAYS);
            log.info("Updated user roles for {}: {}", email, roles);
        } catch (Exception e) {
            log.error("Error updating user roles in Redis for {}: {}", email, e.getMessage());
        }
    }

    private List<String> getDefaultRolesForTier(String tier) {
        UserTier userTier = UserTier.fromString(tier);

        switch (userTier) {
            case ENTERPRISE:
                return Arrays.asList("USER", "PREMIUM", "ENTERPRISE", "ADMIN");
            case PREMIUM:
                return Arrays.asList("USER", "PREMIUM");
            case FREE:
            default:
                return Arrays.asList("USER");
        }
    }

    public boolean canUpgradeTier(String currentTier, String targetTier) {
        UserTier current = UserTier.fromString(currentTier);
        UserTier target = UserTier.fromString(targetTier);

        switch (current) {
            case FREE:
                return target == UserTier.PREMIUM || target == UserTier.ENTERPRISE;
            case PREMIUM:
                return target == UserTier.ENTERPRISE;
            case ENTERPRISE:
                return false;
            default:
                return false;
        }
    }

    public TierInfo getTierInfo(String tier) {
        UserTier userTier = UserTier.fromString(tier);
        Long tokenValidity = getTokenExpirationForTier(tier);
        List<String> roles = getDefaultRolesForTier(tier);

        return TierInfo.builder()
            .tier(userTier.getValue())
            .tokenValiditySeconds(tokenValidity)
            .roles(roles)
            .build();
    }

    public UserTierService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
}