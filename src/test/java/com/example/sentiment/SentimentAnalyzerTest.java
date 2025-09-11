package com.example.sentiment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SentimentAnalyzerTest {

    private static SentimentAnalyzer analyzer = new SentimentAnalyzer();

    @Test
    public void testAnalyzePositive() {
        String text = "I love this product! It's amazing.";
        SentimentAnalyzer.SentimentResult result = analyzer.analyze(text);
        assertNotNull(result);
        assertEquals("Positive", result.getSentiment());
    }

    @Test
    public void testAnalyzeNegative() {
        String text = "I hate this product. It's terrible.";
        SentimentAnalyzer.SentimentResult result = analyzer.analyze(text);
        assertNotNull(result);
        assertEquals("Negative", result.getSentiment());
    }

    @Test
    public void testAnalyzeNeutral() {
        String text = "This is a movie.";
        SentimentAnalyzer.SentimentResult result = analyzer.analyze(text);
        assertNotNull(result);
        assertEquals("Neutral", result.getSentiment());
    }
}
