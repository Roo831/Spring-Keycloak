package com.example.keycloakdemo.controller;

import com.example.keycloakdemo.dto.AuthRequest;
import com.example.keycloakdemo.dto.AuthResponse;
import com.example.keycloakdemo.dto.RegisterRequest;
import com.example.keycloakdemo.service.KeycloakAdminService;
import com.example.keycloakdemo.service.KeycloakAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    private final KeycloakAdminService keycloakAdminService;
    private final KeycloakAuthService keycloakAuthService;

    @Autowired
    public AuthController(KeycloakAdminService keycloakAdminService, KeycloakAuthService keycloakAuthService) {
        this.keycloakAdminService = keycloakAdminService;
        this.keycloakAuthService = keycloakAuthService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        keycloakAdminService.createUser(request);
        return ResponseEntity.ok("User created successfully");
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(keycloakAuthService.authenticate(request));
    }
}