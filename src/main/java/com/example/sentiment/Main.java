package com.example.sentiment;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = "reviews.txt";
        if (args.length > 0) {
            filePath = args[0];
        }

        try {
            List<String> reviews = Files.readAllLines(Paths.get(filePath));
            SentimentAnalyzer analyzer = new SentimentAnalyzer();

            for (String review : reviews) {
                System.out.println("Review: \"" + review + "\"");
                SentimentAnalyzer.SentimentResult result = analyzer.analyze(review);
                System.out.println("Sentiment: " + result.getSentiment());
                System.out.println("Confidence: " + result.getConfidence());
                System.out.println("--------------------");
            }
        } catch (IOException e) {
            System.err.println("Error reading reviews file: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("An error occurred during sentiment analysis: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
