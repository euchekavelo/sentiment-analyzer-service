package ru.mephi.sentimentanalyzerservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.mephi.sentimentanalyzerservice.dto.SentimentResponseDto;
import ru.mephi.sentimentanalyzerservice.service.SentimentService;

@RestController
@RequestMapping("/api/sentiment")
public class SentimentController {

    private final SentimentService sentimentService;

    public SentimentController(SentimentService sentimentService) {
        this.sentimentService = sentimentService;
    }

    @GetMapping
    public ResponseEntity<SentimentResponseDto> analyzeSentiment(@RequestParam String text) {
        return ResponseEntity.ok(sentimentService.analyzeSentiment(text));
    }
}
