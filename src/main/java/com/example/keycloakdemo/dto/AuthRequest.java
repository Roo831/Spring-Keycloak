package com.example.keycloakdemo.dto;

import lombok.Data;


public record  AuthRequest( String username, String password) {
}