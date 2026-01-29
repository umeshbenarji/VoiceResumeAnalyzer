package com.example.VoiceResumeAnalyzer.model;

import java.util.List;

public class ResumeResponse {

    private String resumeText;
    private List<String> skills;
    private String suggestedRole;

    public ResumeResponse(String resumeText, List<String> skills, String suggestedRole) {
        this.resumeText = resumeText;
        this.skills = skills;
        this.suggestedRole = suggestedRole;
    }

    public String getResumeText() { return resumeText; }
    public List<String> getSkills() { return skills; }
    public String getSuggestedRole() { return suggestedRole; }
}
