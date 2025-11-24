package ru.mephi.sentimentanalyzerservice.service;

import org.springframework.stereotype.Service;
import ru.mephi.sentimentanalyzerservice.dto.SentimentResponseDto;

@Service
public class SentimentService {

    // Тут можно внедрить зависимость клиента для интеграции с реальной ИИ-моделью.

    public SentimentResponseDto analyzeSentiment(String text) {
        String sentiment = "can't determine";

        if (text.equals("hello")) {
            sentiment = "positive";
        }

        return new SentimentResponseDto(sentiment);
    }
}
