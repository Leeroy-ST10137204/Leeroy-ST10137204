package com.example.sentiment;

import edu.stanford.nlp.ling.CoreAnnotations;
import edu.stanford.nlp.pipeline.Annotation;
import edu.stanford.nlp.pipeline.StanfordCoreNLP;
import edu.stanford.nlp.sentiment.SentimentCoreAnnotations;
import edu.stanford.nlp.util.CoreMap;

import java.util.Properties;

public class SentimentAnalyzer {

    private static StanfordCoreNLP pipeline;

    static {
        Properties props = new Properties();
        props.setProperty("annotators", "tokenize, ssplit, parse, sentiment");
        pipeline = new StanfordCoreNLP(props);
    }

    public static class SentimentResult {
        private String sentiment;
        private double confidence;

        public SentimentResult(String sentiment, double confidence) {
            this.sentiment = sentiment;
            this.confidence = confidence;
        }

        public String getSentiment() {
            return sentiment;
        }

        public double getConfidence() {
            return confidence;
        }

        @Override
        public String toString() {
            return "SentimentResult{" +
                    "sentiment='" + sentiment + '\'' +
                    ", confidence=" + confidence +
                    '}';
        }
    }

    public SentimentResult analyze(String text) {
        if (text == null || text.isEmpty()) {
            return new SentimentResult("Unknown", 0.0);
        }
        Annotation annotation = pipeline.process(text);
        double totalScore = 0;
        int sentenceCount = 0;
        for (CoreMap sentence : annotation.get(CoreAnnotations.SentencesAnnotation.class)) {
            String sentiment = sentence.get(SentimentCoreAnnotations.SentimentClass.class);
            if (sentiment.equalsIgnoreCase("Very positive")) {
                totalScore += 4;
            } else if (sentiment.equalsIgnoreCase("Positive")) {
                totalScore += 3;
            } else if (sentiment.equalsIgnoreCase("Neutral")) {
                totalScore += 2;
            } else if (sentiment.equalsIgnoreCase("Negative")) {
                totalScore += 1;
            } else { // Very negative
                totalScore += 0;
            }
            sentenceCount++;
        }

        if (sentenceCount == 0) {
            return new SentimentResult("Unknown", 0.0);
        }

        double averageScore = totalScore / sentenceCount;

        if (averageScore >= 2.5) {
            return new SentimentResult("Positive", (averageScore - 2) / 2);
        } else if (averageScore < 1.5) {
            return new SentimentResult("Negative", (2 - averageScore) / 2);
        } else {
            return new SentimentResult("Neutral", 1.0 - (Math.abs(averageScore - 2) / 0.5));
        }
    }
}
