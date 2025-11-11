package com.wordcount.service;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class WordCountService {
    
    public int calculateWordCount(String content) {
        if (content == null || content.trim().isEmpty()) {
            return 0;
        }
        
        return (int) Arrays.stream(content.trim().split("\\s+"))
                .filter(word -> !word.isEmpty())
                .count();
    }
    
    public void saveContentToFile(String content, String fileName) throws IOException {
        Path filePath = Paths.get("processed_content", fileName);
        Files.createDirectories(filePath.getParent());
        Files.write(filePath, content.getBytes());
    }
    
    public String readContentFromFile(String filePath) throws IOException {
        return Files.readString(Paths.get(filePath));
    }
    
    public String formatContent(String content, String formatType) {
        switch (formatType.toLowerCase()) {
            case "uppercase":
                return content.toUpperCase();
            case "lowercase":
                return content.toLowerCase();
            case "title":
                return toTitleCase(content);
            default:
                return content;
        }
    }
    
    private String toTitleCase(String content) {
        return Arrays.stream(content.split("\\s+"))
                .map(word -> word.substring(0, 1).toUpperCase() + 
                           word.substring(1).toLowerCase())
                .reduce((a, b) -> a + " " + b)
                .orElse("");
    }
}