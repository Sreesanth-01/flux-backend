package com.expensetracker.smart_expense_tracker.dto.request;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data 
public class AiChatRequest {
    @JsonProperty("message")
    private String message;

    List<ChatMessage> history;

    public AiChatRequest() {
    }

    public AiChatRequest(String message) {
        this.message = message;
    }


    @NoArgsConstructor 
    @AllArgsConstructor 
    @Data 
    public static class ChatMessage{
        private String role;
        private String content;

    }

}
