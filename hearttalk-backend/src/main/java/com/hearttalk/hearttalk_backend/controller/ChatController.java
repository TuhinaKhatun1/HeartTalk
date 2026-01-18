package com.hearttalk.hearttalk_backend.controller;

import java.security.Principal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hearttalk.hearttalk_backend.model.ChatContext;
import com.hearttalk.hearttalk_backend.model.Intent;
import com.hearttalk.hearttalk_backend.model.IntentResult;
import com.hearttalk.hearttalk_backend.model.Mood;
import com.hearttalk.hearttalk_backend.service.ContextService;
import com.hearttalk.hearttalk_backend.service.IntentDetector;
import com.hearttalk.hearttalk_backend.service.MoodDetector;
import com.hearttalk.hearttalk_backend.service.ResponsePlanner;

@RestController
@RequestMapping("/api/secure")
public class ChatController {

    private final MoodDetector moodDetector;
    private final IntentDetector intentDetector;
    private final ResponsePlanner responsePlanner;
    private final ContextService contextService;

    public ChatController(
            MoodDetector moodDetector,
            IntentDetector intentDetector,
            ResponsePlanner responsePlanner,
            ContextService contextService
    ) {
        this.moodDetector = moodDetector;
        this.intentDetector = intentDetector;
        this.responsePlanner = responsePlanner;
        this.contextService = contextService;
    }

    @PostMapping("/chat")
public ResponseEntity<?> chat(
        @RequestBody Map<String, String> body,
        Principal principal
) {
    if (principal == null) {
        return ResponseEntity.status(401).body(
                Map.of("error", "Unauthorized: missing or invalid token")
        );
    }

    String message = body.get("message");
    String email = principal.getName();

    ChatContext ctx = contextService.get(email);
    ctx.addMessage(message);

    IntentResult intentResult = intentDetector.detect(message);
    Intent intent = intentResult.getIntent();

    Mood mood = moodDetector.detect(message);

    ctx.setLastIntent(intent);
    ctx.setLastMood(mood);

    String reply = responsePlanner.plan(intentResult, mood, ctx);

    Map<String, Object> response = new HashMap<>();
    response.put("intent", intent.name());
    response.put("detectedMood", mood.name());
    response.put("botReply", reply);

    return ResponseEntity.ok(response);
}

}
