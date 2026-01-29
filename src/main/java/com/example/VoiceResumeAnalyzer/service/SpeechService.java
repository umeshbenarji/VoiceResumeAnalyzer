package com.example.VoiceResumeAnalyzer.service;

import com.google.cloud.speech.v1.*;
import com.google.protobuf.ByteString;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class SpeechService {

    public String convertSpeechToText(MultipartFile audioFile) throws Exception {

        try (SpeechClient speechClient = SpeechClient.create()) {

            byte[] data = audioFile.getBytes();

            RecognitionAudio audio = RecognitionAudio.newBuilder()
                    .setContent(ByteString.copyFrom(data))
                    .build();

            RecognitionConfig config = RecognitionConfig.newBuilder()
                    .setEncoding(RecognitionConfig.AudioEncoding.LINEAR16)
                    .setLanguageCode("en-US")
                    .build();

            RecognizeResponse response = speechClient.recognize(config, audio);

            StringBuilder text = new StringBuilder();
            for (SpeechRecognitionResult result : response.getResultsList()) {
                text.append(result.getAlternatives(0).getTranscript());
            }

            return text.toString();
        }
    }
}
