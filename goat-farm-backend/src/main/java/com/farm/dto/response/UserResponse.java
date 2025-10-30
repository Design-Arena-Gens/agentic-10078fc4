package com.farm.dto.response;

import java.time.Instant;
import java.util.Set;

public class UserResponse {

    private Long id;
    private String referenceNo;
    private String username;
    private String fullName;
    private String email;
    private String phone;
    private boolean active;
    private Set<String> roles;
    private Instant createdAt;
    private Instant updatedAt;

    public UserResponse(Long id, String referenceNo, String username, String fullName, String email, String phone,
                        boolean active, Set<String> roles, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.referenceNo = referenceNo;
        this.username = username;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.active = active;
        this.roles = roles;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
