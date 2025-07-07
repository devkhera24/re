package io.github.venkat1701.rearclang.infrastructure.security;

import java.security.Principal;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JwtUserPrincipal implements Principal {

    private String email;
    private String name;
    private String tier;
    private List<String> roles;

    @Override
    public String getName() {
        return email;
    }

    public boolean hasRole(String role) {
        return roles != null && roles.contains(role.toUpperCase());
    }

    public boolean hasTier(String tier) {
        return this.tier != null && this.tier.equalsIgnoreCase(tier);
    }
}
