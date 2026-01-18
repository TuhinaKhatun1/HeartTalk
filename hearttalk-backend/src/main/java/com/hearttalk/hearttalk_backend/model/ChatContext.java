package com.hearttalk.hearttalk_backend.model;

import java.util.ArrayList;
import java.util.List;

public class ChatContext {

    private ConversationStage stage;
    private Intent lastIntent;
    private Mood lastMood;
    private final List<String> messages = new ArrayList<>();

    public void addMessage(String msg) {
        messages.add(msg);
    }

    public ConversationStage getStage() {
        return stage;
    }

    public void setStage(ConversationStage stage) {
        this.stage = stage;
    }

    public Intent getLastIntent() {
        return lastIntent;
    }

    public void setLastIntent(Intent lastIntent) {
        this.lastIntent = lastIntent;
    }

    public Mood getLastMood() {
        return lastMood;
    }

    public void setLastMood(Mood lastMood) {
        this.lastMood = lastMood;
    }

    public String getLastUserMessage() {
    if (messages.isEmpty()) return "";
    return messages.get(messages.size() - 1);
}

}
