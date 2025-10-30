package com.farm.dto.response;

import java.time.Instant;
import java.util.Set;

public class AuthResponse {

    private String token;
    private Instant issuedAt;
    private Instant expiresAt;
    private String username;
    private Set<String> roles;

    public AuthResponse(String token, Instant issuedAt, Instant expiresAt, String username, Set<String> roles) {
        this.token = token;
        this.issuedAt = issuedAt;
        this.expiresAt = expiresAt;
        this.username = username;
        this.roles = roles;
    }

    public String getToken() {
        return token;
    }

    public Instant getIssuedAt() {
        return issuedAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public String getUsername() {
        return username;
    }

    public Set<String> getRoles() {
        return roles;
    }
}
