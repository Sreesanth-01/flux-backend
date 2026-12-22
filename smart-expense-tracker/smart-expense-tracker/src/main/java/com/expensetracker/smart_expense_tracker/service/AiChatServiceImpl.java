package com.expensetracker.smart_expense_tracker.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import com.expensetracker.smart_expense_tracker.dto.request.AiChatRequest;

import tools.jackson.databind.JsonNode;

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
    public String generateResponse(String message, List<AiChatRequest.ChatMessage> history){

        String endpoint = "v1beta/models/" + model +":generateContent";

       List<Map<String,Object>> contents = new ArrayList<>();

       if(history!=null){
        for(AiChatRequest.ChatMessage chatMessage : history){   //add previous messages
            String role = chatMessage.getRole();

            contents.add(
                Map.of(
                    "role","user".equals(role) ? "user" : "model",

                    "parts", List.of(
                        Map.of(
                            "text",chatMessage.getContent()
                        )
                    )
                )
            );

            
        }
    }
    contents.add(                                   //Add current user message
        Map.of(
            "role", "user",
            "parts", List.of(
                Map.of("text",message)
            )
        )
    );
    Map<String, Object> requestBody = Map.of(
        "systemInstruction", Map.of(
            "parts",List.of(
                Map.of(
                    "text","You are FLUX AI, a helpful assistant inside a Smart Expense Tracker. Help users understand budgetting, saving, expenses, and personal finance basics. Keep answers clear, practical and beginner-friendly. Do not claim to know a user's financial data unless it is provided in the conversation"
                )
            )
        ),
        "contents",contents
    );

        try {
            JsonNode response = restClient.post()
                .uri(endpoint)
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(JsonNode.class);

            if (response == null || !response.path("candidates").isArray() || response.path("candidates").isEmpty()) {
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
        catch (RestClientResponseException e) {

            System.err.println("Gemini HTTP Status: " + e.getStatusCode());
            System.err.println("Gemini Error Response: " + e.getResponseBodyAsString());

            throw new RuntimeException("Gemini API request failed");
        }
    }
}
