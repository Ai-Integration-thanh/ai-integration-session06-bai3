package com.example.banking.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {

    private final ChatClient chatClient;

    public BankingAgentController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultTools("bankTransferTool")
                .build();
    }

    @PostMapping("/chat")
    public Map<String, Object> processBankingChat(@RequestBody Map<String, String> payload) {
        String userPrompt = payload.get("prompt");
        String aiResponse = this.chatClient.prompt()
                .user(userPrompt)
                .call()
                .content();

        return Map.of("status", "SUCCESS", "prompt", userPrompt, "agentResponse", aiResponse);
    }
}
