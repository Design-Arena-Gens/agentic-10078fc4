package com.farm.dto.request;

import com.farm.entity.enums.UserRole;
import jakarta.validation.constraints.NotEmpty;
import java.util.Set;

public class UpdateUserRolesRequest {

    @NotEmpty
    private Set<UserRole> roles;

    public Set<UserRole> getRoles() {
        return roles;
    }

    public void setRoles(Set<UserRole> roles) {
        this.roles = roles;
    }
}
