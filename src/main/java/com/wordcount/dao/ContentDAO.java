package com.wordcount.dao;

import com.wordcount.entity.ContentEntity;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ContentDAO {
    private static final String DB_URL = "jdbc:h2:mem:wordcount;DB_CLOSE_DELAY=-1";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";
    
    public ContentDAO() {
        initializeDatabase();
    }
    
    private void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String createTable = "CREATE TABLE IF NOT EXISTS content (" +
                "id BIGINT AUTO_INCREMENT PRIMARY KEY," +
                "content CLOB," +
                "word_count INT," +
                "file_name VARCHAR(255)," +
                "created_at TIMESTAMP)";
            conn.createStatement().execute(createTable);
        } catch (SQLException e) {
            throw new RuntimeException("Database initialization failed", e);
        }
    }
    
    public Long save(ContentEntity entity) {
        String sql = "INSERT INTO content (content, word_count, file_name, created_at) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, entity.getContent());
            stmt.setInt(2, entity.getWordCount());
            stmt.setString(3, entity.getFileName());
            stmt.setTimestamp(4, Timestamp.valueOf(entity.getCreatedAt()));
            
            stmt.executeUpdate();
            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                return keys.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Save operation failed", e);
        }
        return null;
    }
    
    public List<ContentEntity> findAll() {
        List<ContentEntity> results = new ArrayList<>();
        String sql = "SELECT * FROM content ORDER BY created_at DESC";
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                ContentEntity entity = new ContentEntity();
                entity.setId(rs.getLong("id"));
                entity.setContent(rs.getString("content"));
                entity.setWordCount(rs.getInt("word_count"));
                entity.setFileName(rs.getString("file_name"));
                entity.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                results.add(entity);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Find operation failed", e);
        }
        return results;
    }
}