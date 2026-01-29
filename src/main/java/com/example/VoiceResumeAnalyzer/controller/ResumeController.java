package com.example.VoiceResumeAnalyzer.controller;

import com.example.VoiceResumeAnalyzer.model.ResumeResponse;
import com.example.VoiceResumeAnalyzer.service.JobMatcherService;
import com.example.VoiceResumeAnalyzer.service.ResumeAnalyzerService;
import com.example.VoiceResumeAnalyzer.service.SpeechService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final SpeechService speechService;
    private final ResumeAnalyzerService analyzerService;
    private final JobMatcherService matcherService;

    public ResumeController(SpeechService speechService,
                            ResumeAnalyzerService analyzerService,
                            JobMatcherService matcherService) {
        this.speechService = speechService;
        this.analyzerService = analyzerService;
        this.matcherService = matcherService;
    }

    @PostMapping("/analyze")
    public ResumeResponse analyze(@RequestParam("audio") MultipartFile audioFile) throws Exception {

        String resumeText = speechService.convertSpeechToText(audioFile);
        List<String> skills = analyzerService.extractSkills(resumeText);
        String jobRole = matcherService.matchJob(skills);

        return new ResumeResponse(resumeText, skills, jobRole);
    }
}

