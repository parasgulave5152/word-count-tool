package com.wordcount.repository;

import com.wordcount.dao.ContentDAO;
import com.wordcount.entity.ContentEntity;
import java.util.List;

public class ContentRepository {
    private final ContentDAO contentDAO;
    
    public ContentRepository() {
        this.contentDAO = new ContentDAO();
    }
    
    public Long saveContent(ContentEntity content) {
        return contentDAO.save(content);
    }
    
    public List<ContentEntity> getAllContent() {
        return contentDAO.findAll();
    }
    
    public int getTotalProcessedWords() {
        return getAllContent().stream()
                .mapToInt(ContentEntity::getWordCount)
                .sum();
    }
}