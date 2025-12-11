package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.ChatRequest;
import com.example.demo.dto.ChatResponse;

@RestController
    public class ChatController {
       
        
            @Qualifier("googleRestTemplate")
            @Autowired
            private RestTemplate restTemplate;
        
            @Value("${google.api.url}")
            private String apiUrl;
        
            @GetMapping("/chat")
            public String chat(@RequestParam String prompt) {
        
                ChatRequest request = new ChatRequest(prompt);
        
                ChatResponse response =
                    restTemplate.postForObject(apiUrl, request, ChatResponse.class);
        
                if (response == null ||
                    response.getCandidates() == null ||
                    response.getCandidates().isEmpty()) {
                    return "No response";
                }
        
                return response.getCandidates()
                        .get(0)
                        .getContent()
                        .getParts()
                        .get(0)
                        .getText();
            }
        }
        
    

