package com.example.Client;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
public class DemoController {

    private final WebClient webClient;

    public DemoController(WebClient webClient) {
        this.webClient = webClient;
    }

    @GetMapping("/test-oidc")
    public Mono<String> testOidc() {
        return webClient.get()
                .uri("/hello") // Assuming the resource server has a /hello endpoint
                .retrieve()
                .bodyToMono(String.class)
                .onErrorResume(e -> Mono.just("Error calling resource server: " + e.getMessage()));
    }
}
