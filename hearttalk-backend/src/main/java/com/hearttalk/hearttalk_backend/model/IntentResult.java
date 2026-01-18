package com.hearttalk.hearttalk_backend.model;

public class IntentResult {

    private final Intent intent;
    private final double confidence;

    public IntentResult(Intent intent, double confidence) {
        this.intent = intent;
        this.confidence = confidence;
    }

    public Intent getIntent() {
        return intent;
    }

    public double getConfidence() {
        return confidence;
    }
}
