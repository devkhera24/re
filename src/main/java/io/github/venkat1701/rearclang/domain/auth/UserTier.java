package io.github.venkat1701.rearclang.domain.auth;

public enum UserTier {
    FREE("free"),
    PREMIUM("premium"),
    ENTERPRISE("enterprise");

    private final String value;

    UserTier(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static UserTier fromString(String value) {
        for (UserTier tier : UserTier.values()) {
            if (tier.value.equalsIgnoreCase(value)) {
                return tier;
            }
        }
        return FREE;
    }
}