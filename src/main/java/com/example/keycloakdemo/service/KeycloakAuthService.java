package com.example.keycloakdemo.service;

import com.example.keycloakdemo.dto.AuthRequest;
import com.example.keycloakdemo.dto.AuthResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class KeycloakAuthService {

    @Value("${keycloak.server-url}")
    private String serverUrl;

    @Value("${keycloak.realm}")
    private String realm;

    @Value("${keycloak.client-id}")
    private String clientId;


    private final WebClient webClient = WebClient.create();

    public AuthResponse authenticate(AuthRequest request) {
        WebClient.RequestBodySpec spec = webClient.post()
                .uri(serverUrl + "/realms/" + realm + "/protocol/openid-connect/token")
                .header("Content-Type", "application/x-www-form-urlencoded");

        String body = "grant_type=password" +
                "&client_id=" + clientId +
                "&username=" + request.username() +
                "&password=" + request.password();

        Mono<Map> response = spec.bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class);

        Map<String, Object> tokenResponse = response.block();

        return new AuthResponse((String) tokenResponse.get("access_token"), (String) tokenResponse.get("refresh_token"));
    }
}