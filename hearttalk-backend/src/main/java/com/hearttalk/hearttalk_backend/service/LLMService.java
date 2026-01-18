package com.hearttalk.hearttalk_backend.service;

import org.springframework.stereotype.Service;

@Service
public class LLMService {

    public String generateReply(String message) {
        System.out.println("🔥 LLM FALLBACK CALLED with message: " + message);

        return "LLM fallback response for: " + message;
    }
}
