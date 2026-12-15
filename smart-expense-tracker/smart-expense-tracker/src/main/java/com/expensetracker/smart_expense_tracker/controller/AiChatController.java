package com.expensetracker.smart_expense_tracker.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.smart_expense_tracker.dto.request.AiChatRequest;
import com.expensetracker.smart_expense_tracker.dto.response.AiChatResponse;
import com.expensetracker.smart_expense_tracker.service.AiChatService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController 
@RequestMapping("/api/ai")
public class AiChatController {
    private final AiChatService aiChatService;

    public AiChatController(AiChatService aiChatService){
        this.aiChatService = aiChatService;
    }

    @PostMapping("/chat")
    public ResponseEntity<Object> chat(@RequestBody AiChatRequest chatRequest){
        String reply = aiChatService.generateResponse(chatRequest.getMessage());

        return ResponseEntity.ok(
            new AiChatResponse(reply)
        );
    }
}
