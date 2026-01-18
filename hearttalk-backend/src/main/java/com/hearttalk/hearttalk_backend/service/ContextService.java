package com.hearttalk.hearttalk_backend.service;

import com.hearttalk.hearttalk_backend.model.ChatContext;
import com.hearttalk.hearttalk_backend.model.ConversationStage;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class ContextService {

    private final ConcurrentHashMap<String, ChatContext> contexts = new ConcurrentHashMap<>();

    public ChatContext get(String email) {
        return contexts.computeIfAbsent(email, e -> {
            ChatContext ctx = new ChatContext();
            ctx.setStage(ConversationStage.START);
            return ctx;
        });
    }
}
