package com.expensetracker.smart_expense_tracker.service;

import java.util.List;

import com.expensetracker.smart_expense_tracker.dto.request.AiChatRequest;

public interface AiChatService {
    public String generateResponse(String message, List<AiChatRequest.ChatMessage> history);
    
} 
