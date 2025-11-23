package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
public class ResourceServerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldAllowAccessWithValidToken() throws Exception {
        mockMvc.perform(get("/hello")
                .with(jwt().jwt(jwt -> jwt.claim("aud", "my-api-audience"))))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello World"));
    }

    @Test
    void shouldDenyAccessWithInvalidAudience() throws Exception {
        mockMvc.perform(get("/hello")
                .with(jwt().jwt(jwt -> jwt.claim("aud", "wrong-audience"))))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void shouldDenyAccessWithoutToken() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isUnauthorized());
    }
}
