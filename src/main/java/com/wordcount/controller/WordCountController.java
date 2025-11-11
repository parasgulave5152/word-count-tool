package com.wordcount.controller;

import com.wordcount.entity.ContentEntity;
import com.wordcount.repository.ContentRepository;
import com.wordcount.service.WordCountService;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

public class WordCountController {
    private final WordCountService wordCountService;
    private final ContentRepository contentRepository;
    
    public WordCountController() {
        this.wordCountService = new WordCountService();
        this.contentRepository = new ContentRepository();
    }
    
    public int processContent(String content, String fileName) {
        try {
            int wordCount = wordCountService.calculateWordCount(content);
            
            // Save to file
            wordCountService.saveContentToFile(content, fileName);
            
            // Save to database
            ContentEntity entity = new ContentEntity(content, wordCount, fileName);
            contentRepository.saveContent(entity);
            
            return wordCount;
        } catch (IOException e) {
            throw new RuntimeException("Content processing failed", e);
        }
    }
    
    public int processFileContent(String filePath) {
        try {
            String content = wordCountService.readContentFromFile(filePath);
            String fileName = Paths.get(filePath).getFileName().toString();
            return processContent(content, fileName);
        } catch (IOException e) {
            throw new RuntimeException("File processing failed", e);
        }
    }
    
    public String formatContent(String content, String formatType) {
        return wordCountService.formatContent(content, formatType);
    }
    
    public List<ContentEntity> getProcessingHistory() {
        return contentRepository.getAllContent();
    }
    
    public int getTotalProcessedWords() {
        return contentRepository.getTotalProcessedWords();
    }
}