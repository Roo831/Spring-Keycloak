package com.example.keycloakdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ModeratorController {

    @GetMapping("/moderator")
    public String moderatorEndpoint() {
        return "Moderator access";
    }
}
