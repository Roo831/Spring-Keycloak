package com.example.keycloakdemo.dto;


public record AuthResponse(String accessToken, String refreshToken) {
}