package com.libraflow;

import com.libraflow.ui.LibraFlowApp;

import javax.swing.*;

/**
 * LibraFlow — Library Management System
 * Powered by Hibernate ORM + Java Swing UI
 *
 * Inspired by SkillSet Dashboard design
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new LibraFlowApp();
        });
    }
}
