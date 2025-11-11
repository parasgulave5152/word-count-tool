package com.wordcount.entity;

import java.time.LocalDateTime;

public class ContentEntity {
    private Long id;
    private String content;
    private int wordCount;
    private LocalDateTime createdAt;
    private String fileName;
    
    public ContentEntity() {}
    
    public ContentEntity(String content, int wordCount, String fileName) {
        this.content = content;
        this.wordCount = wordCount;
        this.fileName = fileName;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public int getWordCount() { return wordCount; }
    public void setWordCount(int wordCount) { this.wordCount = wordCount; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
}