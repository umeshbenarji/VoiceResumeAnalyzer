package com.example.VoiceResumeAnalyzer.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/voice")
public class VoiceController {

    @Value("${speech.enabled:false}")
    private boolean speechEnabled;

    @GetMapping("/analyze")
    public Map<String, String> analyze() {

        if (!speechEnabled) {
            return Map.of(
                    "status", "MOCK",
                    "transcript", "Experienced Java developer with Spring Boot and REST APIs"
            );
        }

        return Map.of(
                "status", "REAL",
                "message", "Speech API enabled"
        );
    }
}
