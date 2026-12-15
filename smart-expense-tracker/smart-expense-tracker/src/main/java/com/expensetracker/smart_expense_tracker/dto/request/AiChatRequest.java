package com.expensetracker.smart_expense_tracker.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;



public class AiChatRequest {
    @JsonProperty("message")
    private String message;

    public AiChatRequest() {
    }

    public AiChatRequest(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
