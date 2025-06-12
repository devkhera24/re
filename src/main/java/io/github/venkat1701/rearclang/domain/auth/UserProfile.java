package io.github.venkat1701.rearclang.domain.auth;

import java.util.List;

public class UserProfile {
    private String email;
    private String name;
    private String picture;
    private List<String> roles;
    private String tier;

    public static UserProfileBuilder builder() {
        return new UserProfileBuilder();
    }

    public String getEmail() {
        return email;
    }
    public String getName() {
        return name;
    }
    public String getPicture() {
        return picture;
    }
    public List<String> getRoles() {
        return roles;
    }
    public String getTier() {
        return tier;
    }

    public static class UserProfileBuilder {
        private String email;
        private String name;
        private String picture;
        private List<String> roles;
        private String tier;

        public UserProfileBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserProfileBuilder name(String name) {
            this.name = name;
            return this;
        }

        public UserProfileBuilder picture(String picture) {
            this.picture = picture;
            return this;
        }

        public UserProfileBuilder roles(List<String> roles) {
            this.roles = roles;
            return this;
        }

        public UserProfileBuilder tier(String tier) {
            this.tier = tier;
            return this;
        }

        public UserProfile build() {
            UserProfile profile = new UserProfile();
            profile.email = this.email;
            profile.name = this.name;
            profile.picture = this.picture;
            profile.roles = this.roles;
            profile.tier = this.tier;
            return profile;
        }
    }
}
