package com.hearttalk.hearttalk_backend.service;

import com.hearttalk.hearttalk_backend.model.Intent;
import com.hearttalk.hearttalk_backend.model.IntentResult;
import org.springframework.stereotype.Component;

@Component
public class IntentDetector {

    public IntentResult detect(String message) {
        String msg = message.toLowerCase();

        if (msg.contains("slap") || msg.contains("hit")) {
            return new IntentResult(Intent.AGGRESSION, 0.95);
        }

        if (msg.contains("help") || msg.contains("support")) {
            return new IntentResult(Intent.SEEK_SUPPORT, 0.9);
        }

        if (msg.contains("i feel") || msg.contains("i think")) {
            return new IntentResult(Intent.SELF_REFLECTION, 0.8);
        }

        if (msg.contains("hate") || msg.contains("angry") || msg.contains("tired")) {
            return new IntentResult(Intent.VENTING, 0.7);
        }

        return new IntentResult(Intent.GENERAL_CHAT, 0.3);
    }
}
