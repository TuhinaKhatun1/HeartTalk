package com.hearttalk.hearttalk_backend.service;

import com.hearttalk.hearttalk_backend.model.ChatContext;
import com.hearttalk.hearttalk_backend.model.ConversationStage;
import com.hearttalk.hearttalk_backend.model.Intent;
import com.hearttalk.hearttalk_backend.model.IntentResult;
import com.hearttalk.hearttalk_backend.model.Mood;
import org.springframework.stereotype.Component;

@Component
public class ResponsePlanner {
        
        private final LLMService llmService;

      public ResponsePlanner(LLMService llmService) {
        this.llmService = llmService;
    }

  public String plan(IntentResult result, Mood mood, ChatContext ctx) {

    // ✅ Always initialize stage first
    if (ctx.getStage() == null) {
        ctx.setStage(ConversationStage.START);
    }

    ConversationStage stage = ctx.getStage();
    Intent intent = result.getIntent();   // ✅ DECLARE ONCE
    double confidence = result.getConfidence();

    // 🔥 LLM fallback (rules failed)
    if (intent == Intent.GENERAL_CHAT && confidence < 0.5) {
        return llmService.generateReply(ctx.getLastUserMessage());
    }

    // 🚨 Safety override
    if (intent == Intent.AGGRESSION) {
        ctx.setStage(ConversationStage.SUPPORTING);
        return "I want to keep this space safe for both of us. Let’s slow down for a moment. What’s making you feel this angry?";
    }

    // 1️⃣ Start
    if (stage == ConversationStage.START) {
        ctx.setStage(ConversationStage.ASKED_CONTEXT);
        return "I'm here with you. What's been weighing on you lately?";
    }

    // 2️⃣ Ask context
    if (stage == ConversationStage.ASKED_CONTEXT) {
        ctx.setStage(ConversationStage.USER_EXPLAINING);
        return switch (mood) {
            case SAD -> "That sounds really heavy. Do you want to tell me what made you feel this way?";
            case ANXIOUS -> "It sounds stressful. What’s the part that worries you the most?";
            case ANGRY -> "I hear frustration. What happened exactly?";
            default -> "I’m listening. Tell me more.";
        };
    }

    // 3️⃣ Support
    if (stage == ConversationStage.USER_EXPLAINING) {
        ctx.setStage(ConversationStage.SUPPORTING);
        return switch (intent) {
            case SEEK_SUPPORT -> "You don’t have to go through this alone. I’m here with you.";
            case SELF_REFLECTION -> "That insight about yourself is important. How does it make you feel now?";
            case VENTING -> "It makes sense you feel this way after what you described.";
            default -> "Thanks for sharing that with me.";
        };
    }

    // 4️⃣ Ongoing support
    if (stage == ConversationStage.SUPPORTING) {
        return switch (intent) {
            case SEEK_SUPPORT -> "Would you like to talk about one small thing that might help right now?";
            case SELF_REFLECTION -> "That sounds important. What do you think this means for you?";
            case VENTING -> "It’s okay to let this out. Do you want to keep talking about it?";
            default -> "I’m here with you.";
        };
    }

    return "I’m still here with you.";
}
}