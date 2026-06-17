package com.integretion_service.integretion_service.integretion;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Component
public class AIIntegration {

    private final RestClient restClient = RestClient.create();

    @Value("${deepseek.api.url}")
    private String apiUrl;
    @Value("${deepseek.api.key}")
    private String apiKey;

    public String askDeepSeek(String prompt) {
        try {
            Map<String, Object> requestBody = Map.of(
                    "model", "llama-3.1-8b-instant",
                    "messages", List.of(
                            Map.of("role", "system", "content", "Ты эксперт-путеводитель. Отвечай на русском языке..."),
                            Map.of("role", "user", "content", prompt)
                    )
            );

            JsonNode response = restClient.post()
                    .uri(apiUrl)
                    .header("Authorization", "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(requestBody)
                    .retrieve()
                    .body(JsonNode.class);

            return response.get("choices").get(0).get("message").get("content").asText();

        } catch (Exception e) {
            return "К сожалению, ИИ-ассистент сейчас недоступен.";
        }
    }
}