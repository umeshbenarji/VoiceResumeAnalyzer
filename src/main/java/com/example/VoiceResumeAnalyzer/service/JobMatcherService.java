package com.example.VoiceResumeAnalyzer.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobMatcherService {

    public String matchJob(List<String> skills) {

        if (skills.contains("java") && skills.contains("spring")) {
            return "Java Backend Developer";
        }
        if (skills.contains("react") && skills.contains("javascript")) {
            return "Frontend Developer";
        }
        if (skills.contains("python") && skills.contains("aws")) {
            return "Cloud Engineer";
        }
        return "Software Developer Trainee";
    }
}

