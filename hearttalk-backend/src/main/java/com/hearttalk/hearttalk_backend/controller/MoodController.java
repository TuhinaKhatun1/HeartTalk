package com.hearttalk.hearttalk_backend.controller;

import com.hearttalk.hearttalk_backend.model.Mood;
import com.hearttalk.hearttalk_backend.model.MoodEntry;
import com.hearttalk.hearttalk_backend.repository.MoodEntryRepository;
import com.hearttalk.hearttalk_backend.service.MoodDetector;

import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/secure")
public class MoodController {

    private final MoodEntryRepository moodEntryRepository;
    private final MoodDetector moodDetector;

    public MoodController(
            MoodEntryRepository moodEntryRepository,
            MoodDetector moodDetector
    ) {
        this.moodEntryRepository = moodEntryRepository;
        this.moodDetector = moodDetector;
    }

    // Analyze a message & store mood
    @PostMapping("/message")
    public Map<String, Object> analyzeMessage(
            @RequestBody Map<String, String> body,
            Principal principal
    ) {
        String message = body.get("message");
        String email = principal.getName();

        Mood mood = moodDetector.detect(message);

        MoodEntry entry = new MoodEntry();
        entry.setUserEmail(email);
        entry.setMessage(message);
        entry.setDetectedMood(mood.name());
        entry.setTimestamp(LocalDateTime.now());

        moodEntryRepository.save(entry);

        Map<String, Object> response = new HashMap<>();
        response.put("detectedMood", mood.name());
        response.put("timestamp", entry.getTimestamp());

        return response;
    }

    // Fetch mood history
    @GetMapping("/history")
    public List<Map<String, Object>> getMoodHistory(Principal principal) {

        String email = principal.getName();

        return moodEntryRepository
                .findByUserEmailOrderByTimestampDesc(email)
                .stream()
                .map(entry -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("message", entry.getMessage());
                    map.put("detectedMood", entry.getDetectedMood());
                    map.put("timestamp", entry.getTimestamp());
                    return map;
                })
                .collect(Collectors.toList());
    }
}
