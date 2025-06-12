package io.github.venkat1701.rearclang.domain.auth;

import java.util.List;

public class TierInfo {
    private String tier;
    private Long tokenValiditySeconds;
    private List<String> roles;

    public static TierInfoBuilder builder() {
        return new TierInfoBuilder();
    }

    public String getTier() { return tier; }
    public Long getTokenValiditySeconds() { return tokenValiditySeconds; }
    public List<String> getRoles() { return roles; }

    public static class TierInfoBuilder {
        private String tier;
        private Long tokenValiditySeconds;
        private List<String> roles;

        public TierInfoBuilder tier(String tier) {
            this.tier = tier;
            return this;
        }

        public TierInfoBuilder tokenValiditySeconds(Long tokenValiditySeconds) {
            this.tokenValiditySeconds = tokenValiditySeconds;
            return this;
        }

        public TierInfoBuilder roles(List<String> roles) {
            this.roles = roles;
            return this;
        }

        public TierInfo build() {
            TierInfo info = new TierInfo();
            info.tier = this.tier;
            info.tokenValiditySeconds = this.tokenValiditySeconds;
            info.roles = this.roles;
            return info;
        }
    }
}

