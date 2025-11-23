package com.example.Client;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.oauth2.IdTokenCredentials;
import com.google.auth.oauth2.IdTokenProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.IOException;

@Configuration
public class OidcClientConfig {

    @Value("${resource.server.url}")
    private String resourceServerUrl;

    @Bean
    public WebClient webClient() {
        return WebClient.builder()
                .baseUrl(resourceServerUrl)
                .filter(addBearerToken())
                .build();
    }

    private ExchangeFilterFunction addBearerToken() {
        return ExchangeFilterFunction.ofRequestProcessor(clientRequest -> {
            try {
                String token = fetchIdToken(resourceServerUrl);
                ClientRequest authorizedRequest = ClientRequest.from(clientRequest)
                        .header("Authorization", "Bearer " + token)
                        .build();
                return Mono.just(authorizedRequest);
            } catch (IOException e) {
                return Mono.error(e);
            }
        });
    }

    private String fetchIdToken(String targetAudience) throws IOException {
        GoogleCredentials credentials = GoogleCredentials.getApplicationDefault();
        if (credentials instanceof IdTokenProvider idTokenProvider) {
            IdTokenCredentials.Builder idTokenBuilder = IdTokenCredentials.newBuilder()
                    .setIdTokenProvider(idTokenProvider)
                    .setTargetAudience(targetAudience);

            IdTokenCredentials idCredentials = idTokenBuilder.build();
            credentials.refresh();
            return idCredentials.getIdToken().getTokenValue();
        }
        throw new IOException("Credentials do not support ID token generation");
    }
}
