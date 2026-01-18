package com.hearttalk.hearttalk_backend.service;

import org.springframework.stereotype.Component;
import com.hearttalk.hearttalk_backend.model.Mood;



@Component
public class MoodDetector {

    public Mood detect(String msg) {
        String m = msg.toLowerCase();

        if (m.contains("sad") || m.contains("hopeless"))
            return Mood.SAD;

        if (m.contains("worried") || m.contains("panic"))
            return Mood.ANXIOUS;

        if (m.contains("angry") || m.contains("frustrated"))
            return Mood.ANGRY;

        if (m.contains("happy") || m.contains("excited"))
            return Mood.HAPPY;

        return Mood.NEUTRAL;
    }
}
