package com.example.keycloakdemo.service;

import com.example.keycloakdemo.dto.AuthRequest;
import com.example.keycloakdemo.dto.AuthResponse;
import com.example.keycloakdemo.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthService(UserService userService, JwtService jwtService, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AuthResponse register(AuthRequest request) {
        User user = userService.create(
                User.builder().
                        email(request.email())
                        .password(passwordEncoder.encode(request.password()))
                        .build()
        );


        var token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }

    @Transactional
    public AuthResponse authenticate(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );
        var user = userService.loadUserByUsername(request.email());
        var token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }
}
