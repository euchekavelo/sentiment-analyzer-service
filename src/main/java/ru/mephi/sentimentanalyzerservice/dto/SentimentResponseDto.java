package ru.mephi.sentimentanalyzerservice.dto;

public class SentimentResponseDto {

    private String sentiment;

    public SentimentResponseDto(String sentiment) {
        this.sentiment = sentiment;
    }

    public String getSentiment() {
        return sentiment;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }
}
