package com.restaurant.ui;

import javax.swing.*;
import java.awt.*;

public class TestLoginFrame extends JFrame {
    
    public TestLoginFrame() {
        initializeComponents();
    }
    
    private void initializeComponents() {
        setTitle("Restaurant Management System - Test Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        JLabel titleLabel = new JLabel("Restaurant Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerPanel.add(titleLabel);
        
        // Login panel
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBorder(BorderFactory.createTitledBorder("Test Login"));
        
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        
        JButton loginButton = new JButton("Login (Test Mode)");
        JButton exitButton = new JButton("Exit");
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0; gbc.gridy = 0; loginPanel.add(usernameLabel, gbc);
        gbc.gridx = 1; loginPanel.add(usernameField, gbc);
        gbc.gridx = 0; gbc.gridy = 1; loginPanel.add(passwordLabel, gbc);
        gbc.gridx = 1; loginPanel.add(passwordField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        loginPanel.add(loginButton, gbc);
        gbc.gridy = 3; loginPanel.add(exitButton, gbc);
        
        // Event handlers
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both username and password.", 
                                           "Login Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // For testing, accept any non-empty credentials
            JOptionPane.showMessageDialog(this, 
                "Test Login Successful!\n" +
                "Username: " + username + "\n" +
                "Note: This is a test mode without database connection.\n" +
                "To use full functionality, please:\n" +
                "1. Set up MySQL database\n" +
                "2. Download mysql-connector-java.jar\n" +
                "3. Run the main application.", 
                "Test Success", JOptionPane.INFORMATION_MESSAGE);
        });
        
        exitButton.addActionListener(e -> System.exit(0));
        
        // Add panels to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(loginPanel, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TestLoginFrame().setVisible(true);
        });
    }
} 