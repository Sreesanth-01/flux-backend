package com.expensetracker.smart_expense_tracker.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.JsonNode;

@Service 
public class AiChatServiceImpl implements AiChatService {

    private final RestClient restClient;

    @Value ("${gemini.api.key}")
    private String apiKey;
    
    @Value("${gemini.api.model}")
    private String model;

    public AiChatServiceImpl(RestClient geminiRestClient){
        this.restClient = geminiRestClient;
    }

    @Override 
    public String generateResponse(String message){

        String endpoint = "v1beta/models/" + model +":generateContent";

        Map<String,Object> requestBody = Map.of(
            "contents", List.of(
                Map.of(
                    "parts",List.of(
                        Map.of(
                            "text",message
                        )
                    )
                )
            )
        );

        JsonNode response = restClient.post()
                            .uri(endpoint)
                            .header("x-goog-api-key", apiKey)
                            .contentType(MediaType.APPLICATION_JSON)
                            .body(requestBody)
                            .retrieve()
                            .body(JsonNode.class);

        if(restClient == null || !response.path("candidates").isArray() || response.path("candidates").isEmpty()){
            throw new IllegalStateException("Gemini returned no generated response");
        }

        return response.path("candidates")
                .get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .asText();
    }
}
