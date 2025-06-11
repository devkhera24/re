package io.github.venkat1701.rearclang.domain.auth;

import java.util.List;

public class UserDetails {

    private String email;
    private String name;
    private String picture;
    private List<String> roles;
    private String tier;

    public UserDetails(String email, String name, String picture, List<String> roles, String tier) {
        this.email = email;
        this.name = name;
        this.picture = picture;
        this.roles = roles;
        this.tier = tier;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getTier() {
        return tier;
    }

    public void setTier(String tier) {
        this.tier = tier;
    }
}
