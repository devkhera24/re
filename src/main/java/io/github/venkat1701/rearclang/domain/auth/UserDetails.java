package io.github.venkat1701.rearclang.domain.auth;

import java.util.List;

public class UserDetails {

    private String email;
    private String name;
    private String picture;
    private List<String> roles;
    private String tier;

    private UserDetails(Builder builder) {
        this.email = builder.email;
        this.name = builder.name;
        this.picture = builder.picture;
        this.roles = builder.roles;
        this.tier = builder.tier;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String email;
        private String name;
        private String picture;
        private List<String> roles;
        private String tier;

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder picture(String picture) {
            this.picture = picture;
            return this;
        }

        public Builder roles(List<String> roles) {
            this.roles = roles;
            return this;
        }

        public Builder tier(String tier) {
            this.tier = tier;
            return this;
        }

        public UserDetails build() {
            return new UserDetails(this);
        }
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

    public void setEmail(String email) {
        this.email = email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public void setTier(String tier) {
        this.tier = tier;
    }
}
