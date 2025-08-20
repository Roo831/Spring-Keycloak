package com.example.keycloakdemo.entity;

import org.springframework.security.core.GrantedAuthority;

import java.util.Optional;

public enum Role implements GrantedAuthority {
    USER, MODERATOR, ADMIN;

    @Override
    public String getAuthority() {
        return name();
    }

    public static Optional<Role> fromValue(String value) {
        try {
            return Optional.of(Role.valueOf(value.trim().toUpperCase()));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }
}
