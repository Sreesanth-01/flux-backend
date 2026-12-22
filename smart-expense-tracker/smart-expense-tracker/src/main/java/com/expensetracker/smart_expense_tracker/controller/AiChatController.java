package com.expensetracker.smart_expense_tracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.expensetracker.smart_expense_tracker.dto.request.AiChatRequest;
import com.expensetracker.smart_expense_tracker.dto.response.AiChatResponse;
import com.expensetracker.smart_expense_tracker.service.AiChatService;
import com.expensetracker.smart_expense_tracker.service.RateLimitService;


@RestController 
@RequestMapping("/api/ai")
public class AiChatController {
    private final AiChatService aiChatService;
    private final RateLimitService rateLimitService;

    public AiChatController(AiChatService aiChatService, RateLimitService rateLimitService){
        this.aiChatService = aiChatService;
        this.rateLimitService = rateLimitService;
    }

    @PostMapping("/chat")
    public ResponseEntity<Object> chat(@RequestBody AiChatRequest request, @AuthenticationPrincipal String email){
        System.out.println("Logged in user :"+email);
        if (request == null) {
        return ResponseEntity.badRequest()
                .body("Request body is missing");
    }

    System.out.println("Request received successfully");

    if (request.getMessage() == null) {
        System.out.println("ERROR: Message is null");

        return ResponseEntity.badRequest()
                .body("Message field is missing");
    }

    System.out.println("Message length: " + request.getMessage().length());

    if (request.getMessage().isBlank()) {
        return ResponseEntity.badRequest()
                .body("Message cannot be empty");
    }

    if (request.getMessage().length() > 4000) {
        return ResponseEntity.badRequest()
                .body("Message exceeds 4000 characters");
    }

    System.out.println("Calling Gemini service now...");

    if(!rateLimitService.isAllowed(email)){
        throw new ResponseStatusException(HttpStatus.TOO_MANY_REQUESTS,"Toomany requests. Please try again later");
    }

    try {
        String reply = aiChatService.generateResponse(request.getMessage(), request.getHistory());

        System.out.println("Gemini response received");

        return ResponseEntity.ok(
                new AiChatResponse(reply)
        );

    } catch (Exception e) {

        System.err.println("AI CHAT ERROR: " + e.getMessage());
        e.printStackTrace();

        return ResponseEntity.internalServerError()
                .body("AI service failed. Check backend logs.");
    }
    }
}
