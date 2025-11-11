package com.wordcount.gui;

import com.wordcount.controller.WordCountController;
import com.wordcount.entity.ContentEntity;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class WordCountGUI extends JFrame {
    private final WordCountController controller;
    private JTextArea contentArea;
    private JLabel wordCountLabel;
    private JComboBox<String> formatComboBox;
    private JTextArea historyArea;
    
    public WordCountGUI() {
        this.controller = new WordCountController();
        initializeGUI();
    }
    
    private void initializeGUI() {
        setTitle("Word Count Tool");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Main content panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Input panel
        JPanel inputPanel = createInputPanel();
        mainPanel.add(inputPanel, BorderLayout.CENTER);
        
        // Control panel
        JPanel controlPanel = createControlPanel();
        mainPanel.add(controlPanel, BorderLayout.SOUTH);
        
        // History panel
        JPanel historyPanel = createHistoryPanel();
        
        // Split pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, mainPanel, historyPanel);
        splitPane.setDividerLocation(500);
        
        add(splitPane, BorderLayout.CENTER);
        
        // Status panel
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wordCountLabel = new JLabel("Words: 0");
        statusPanel.add(wordCountLabel);
        add(statusPanel, BorderLayout.SOUTH);
        
        setSize(800, 600);
        setLocationRelativeTo(null);
    }
    
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Content Input"));
        
        contentArea = new JTextArea(15, 40);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(contentArea);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createControlPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JButton countButton = new JButton("Count Words");
        countButton.addActionListener(this::countWords);
        
        JButton loadFileButton = new JButton("Load File");
        loadFileButton.addActionListener(this::loadFile);
        
        JButton saveButton = new JButton("Save Content");
        saveButton.addActionListener(this::saveContent);
        
        formatComboBox = new JComboBox<>(new String[]{"Original", "Uppercase", "Lowercase", "Title"});
        JButton formatButton = new JButton("Format");
        formatButton.addActionListener(this::formatContent);
        
        JButton clearButton = new JButton("Clear");
        clearButton.addActionListener(e -> {
            contentArea.setText("");
            wordCountLabel.setText("Words: 0");
        });
        
        panel.add(countButton);
        panel.add(loadFileButton);
        panel.add(saveButton);
        panel.add(new JLabel("Format:"));
        panel.add(formatComboBox);
        panel.add(formatButton);
        panel.add(clearButton);
        
        return panel;
    }
    
    private JPanel createHistoryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Processing History"));
        
        historyArea = new JTextArea(20, 25);
        historyArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(historyArea);
        
        JButton refreshButton = new JButton("Refresh History");
        refreshButton.addActionListener(e -> updateHistory());
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(refreshButton, BorderLayout.SOUTH);
        
        updateHistory();
        return panel;
    }
    
    private void countWords(ActionEvent e) {
        String content = contentArea.getText();
        if (content.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter some content first!");
            return;
        }
        
        String fileName = "manual_input_" + System.currentTimeMillis() + ".txt";
        int wordCount = controller.processContent(content, fileName);
        wordCountLabel.setText("Words: " + wordCount);
        updateHistory();
        
        JOptionPane.showMessageDialog(this, 
            "Content processed successfully!\\nWord Count: " + wordCount);
    }
    
    private void loadFile(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Text files", "txt", "java", "py", "js", "html", "css"));
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                int wordCount = controller.processFileContent(file.getAbsolutePath());
                wordCountLabel.setText("Words: " + wordCount);
                updateHistory();
                
                JOptionPane.showMessageDialog(this, 
                    "File processed successfully!\\nWord Count: " + wordCount);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error processing file: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void saveContent(ActionEvent e) {
        String content = contentArea.getText();
        if (content.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No content to save!");
            return;
        }
        
        String fileName = JOptionPane.showInputDialog(this, "Enter filename:", "save_content.txt");
        if (fileName != null && !fileName.trim().isEmpty()) {
            int wordCount = controller.processContent(content, fileName);
            wordCountLabel.setText("Words: " + wordCount);
            updateHistory();
            
            JOptionPane.showMessageDialog(this, "Content saved successfully!");
        }
    }
    
    private void formatContent(ActionEvent e) {
        String content = contentArea.getText();
        if (content.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No content to format!");
            return;
        }
        
        String formatType = (String) formatComboBox.getSelectedItem();
        if (!"Original".equals(formatType)) {
            String formattedContent = controller.formatContent(content, formatType);
            contentArea.setText(formattedContent);
        }
    }
    
    private void updateHistory() {
        List<ContentEntity> history = controller.getProcessingHistory();
        StringBuilder sb = new StringBuilder();
        
        sb.append("Total Processed Words: ").append(controller.getTotalProcessedWords()).append("\\n\\n");
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        for (ContentEntity entity : history) {
            sb.append("File: ").append(entity.getFileName()).append("\\n");
            sb.append("Words: ").append(entity.getWordCount()).append("\\n");
            sb.append("Date: ").append(entity.getCreatedAt().format(formatter)).append("\\n");
            sb.append("Preview: ").append(entity.getContent().substring(0, 
                Math.min(50, entity.getContent().length()))).append("...\\n");
            sb.append("---\\n");
        }
        
        historyArea.setText(sb.toString());
    }
}