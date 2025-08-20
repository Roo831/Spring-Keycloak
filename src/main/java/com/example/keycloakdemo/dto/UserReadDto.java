package com.example.keycloakdemo.dto;

import java.time.LocalDateTime;

public record UserReadDto(String email, LocalDateTime createdAt, String role) {
}
