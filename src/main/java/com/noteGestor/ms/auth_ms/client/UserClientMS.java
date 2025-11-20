package com.noteGestor.ms.auth_ms.client;

import com.noteGestor.ms.auth_ms.dto.DtoResponseApi;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class UserClientMS {

    private final WebClient webClient;

    public UserClientMS(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:5001").build();
    }

    public DtoResponseApi registerUser(String username) {
        return webClient.post()
                .uri("/user/createUser/{username}", username)
                .retrieve()
                .bodyToMono(DtoResponseApi.class)
                .block();
    }

    public DtoResponseApi getUserNotes(String username) {
        return webClient.get()
                .uri("/user/getUserNotes/{username}", username)
                .retrieve()
                .bodyToMono(DtoResponseApi.class)
                .block();
    }
}
