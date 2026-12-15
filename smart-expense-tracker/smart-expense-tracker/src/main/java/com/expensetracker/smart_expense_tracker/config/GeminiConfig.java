package com.expensetracker.smart_expense_tracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration 
public class GeminiConfig{

    @Bean 
    public RestClient geminiClient(RestClient.Builder builder){
        
        return builder.baseUrl("https://generativelanguage.googleapis.com")
                        .build();

    }
}