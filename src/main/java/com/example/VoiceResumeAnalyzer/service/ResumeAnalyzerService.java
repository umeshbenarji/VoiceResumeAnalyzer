package com.example.VoiceResumeAnalyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ResumeAnalyzerService {

    private static final List<String> SKILL_DB = List.of(
            "java", "spring", "sql", "html", "css",
            "javascript", "python", "aws", "react"
    );

    public List<String> extractSkills(String text) {

        text = text.toLowerCase();
        List<String> skills = new ArrayList<>();

        for (String skill : SKILL_DB) {
            if (text.contains(skill)) {
                skills.add(skill);
            }
        }
        return skills;
    }
}

