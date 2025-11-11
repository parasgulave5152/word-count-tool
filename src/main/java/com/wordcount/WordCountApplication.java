package com.wordcount;

import com.wordcount.gui.WordCountGUI;
import javax.swing.SwingUtilities;

public class WordCountApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new WordCountGUI().setVisible(true);
        });
    }
}