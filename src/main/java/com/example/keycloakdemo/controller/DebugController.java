package com.example.keycloakdemo.controller;

import com.example.keycloakdemo.dto.UserReadDto;
import com.example.keycloakdemo.entity.Role;
import com.example.keycloakdemo.entity.User;
import com.example.keycloakdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/debug")
public class DebugController {

    private final UserService userService;

    @Autowired
    public DebugController(UserService userService) {
        this.userService = userService;
    }

    @PatchMapping("/changeRole")
    public ResponseEntity<Void> changeRole(@RequestParam("role") String role, @AuthenticationPrincipal User userDetails) {
        userService.changeUserRole(userDetails.getUsername(), role.toUpperCase());
        return ResponseEntity.ok().build();
    }

    @GetMapping()
    public ResponseEntity<UserReadDto> getUserByUsername(@RequestParam String username) {
        return ResponseEntity.ok(userService.getUserByUsername(username));
    }
}
