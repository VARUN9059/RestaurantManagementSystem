package com.restaurant.ui;

import com.restaurant.model.User;
import com.restaurant.service.FoodOrderingService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Login Frame for Food Ordering System
 * Provides login and registration functionality with modern UI
 */
public class LoginFrame extends JFrame {
    private FoodOrderingService service;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField fullNameField;
    private JTextField addressField;
    private JPanel loginPanel;
    private JPanel registerPanel;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    public LoginFrame() {
        service = new FoodOrderingService();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setTitle("Food Ordering System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Create login panel
        loginPanel = createLoginPanel();
        
        // Create register panel
        registerPanel = createRegisterPanel();
        
        // Add panels to main panel
        mainPanel.add(loginPanel, "login");
        mainPanel.add(registerPanel, "register");
    }
    
    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("🍽️ Food Ordering System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Login form
        JPanel loginForm = new JPanel(new GridBagLayout());
        loginForm.setBackground(new Color(248, 249, 250));
        loginForm.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username
        JLabel userLabel = new JLabel("👤 Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        gbc.gridx = 0; gbc.gridy = 0; loginForm.add(userLabel, gbc);
        gbc.gridx = 1; loginForm.add(usernameField, gbc);
        
        // Password
        JLabel passLabel = new JLabel("🔒 Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        gbc.gridx = 0; gbc.gridy = 1; loginForm.add(passLabel, gbc);
        gbc.gridx = 1; loginForm.add(passwordField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(248, 249, 250));
        
        JButton loginButton = new JButton("🚀 Login");
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setBackground(new Color(40, 167, 69));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton switchToRegisterButton = new JButton("📝 New User? Register");
        switchToRegisterButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        switchToRegisterButton.setBackground(new Color(108, 117, 125));
        switchToRegisterButton.setForeground(Color.WHITE);
        switchToRegisterButton.setFocusPainted(false);
        switchToRegisterButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        buttonPanel.add(loginButton);
        buttonPanel.add(switchToRegisterButton);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        loginForm.add(buttonPanel, gbc);
        
        // Event handlers
        loginButton.addActionListener(e -> handleLogin());
        switchToRegisterButton.addActionListener(e -> cardLayout.show(mainPanel, "register"));
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(loginForm, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(248, 249, 250));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 58, 64));
        JLabel titleLabel = new JLabel("📝 Create New Account");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Register form
        JPanel registerForm = new JPanel(new GridBagLayout());
        registerForm.setBackground(new Color(248, 249, 250));
        registerForm.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Username
        JLabel userLabel = new JLabel("👤 Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        JTextField regUsernameField = new JTextField(20);
        regUsernameField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        gbc.gridx = 0; gbc.gridy = 0; registerForm.add(userLabel, gbc);
        gbc.gridx = 1; registerForm.add(regUsernameField, gbc);
        
        // Password
        JLabel passLabel = new JLabel("🔒 Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        JPasswordField regPasswordField = new JPasswordField(20);
        regPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        gbc.gridx = 0; gbc.gridy = 1; registerForm.add(passLabel, gbc);
        gbc.gridx = 1; registerForm.add(regPasswordField, gbc);
        
        // Email
        JLabel emailLabel = new JLabel("📧 Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        emailField = new JTextField(20);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        gbc.gridx = 0; gbc.gridy = 2; registerForm.add(emailLabel, gbc);
        gbc.gridx = 1; registerForm.add(emailField, gbc);
        
        // Phone
        JLabel phoneLabel = new JLabel("📱 Phone:");
        phoneLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        phoneField = new JTextField(20);
        phoneField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        gbc.gridx = 0; gbc.gridy = 3; registerForm.add(phoneLabel, gbc);
        gbc.gridx = 1; registerForm.add(phoneField, gbc);
        
        // Full Name
        JLabel nameLabel = new JLabel("👨‍💼 Full Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        fullNameField = new JTextField(20);
        fullNameField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        gbc.gridx = 0; gbc.gridy = 4; registerForm.add(nameLabel, gbc);
        gbc.gridx = 1; registerForm.add(fullNameField, gbc);
        
        // Address
        JLabel addrLabel = new JLabel("🏠 Address:");
        addrLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        addressField = new JTextField(20);
        addressField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        gbc.gridx = 0; gbc.gridy = 5; registerForm.add(addrLabel, gbc);
        gbc.gridx = 1; registerForm.add(addressField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        buttonPanel.setBackground(new Color(248, 249, 250));
        
        JButton registerButton = new JButton("✅ Register");
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        registerButton.setBackground(new Color(40, 167, 69));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        JButton switchToLoginButton = new JButton("🔙 Back to Login");
        switchToLoginButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        switchToLoginButton.setBackground(new Color(108, 117, 125));
        switchToLoginButton.setForeground(Color.WHITE);
        switchToLoginButton.setFocusPainted(false);
        switchToLoginButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        
        buttonPanel.add(registerButton);
        buttonPanel.add(switchToLoginButton);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        registerForm.add(buttonPanel, gbc);
        
        // Event handlers
        registerButton.addActionListener(e -> handleRegister(regUsernameField, regPasswordField));
        switchToLoginButton.addActionListener(e -> cardLayout.show(mainPanel, "login"));
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(registerForm, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void setupEventHandlers() {
        // Enter key listeners for login
        usernameField.addActionListener(e -> passwordField.requestFocus());
        passwordField.addActionListener(e -> handleLogin());
    }
    
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter both username and password.", 
                "Login Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Test database connection first
        if (!service.testDatabaseConnection()) {
            JOptionPane.showMessageDialog(this, 
                "Database connection failed. Please check your MySQL server and database configuration.", 
                "Connection Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        User user = service.authenticateUser(username, password);
        if (user != null) {
            JOptionPane.showMessageDialog(this, 
                "Login successful! Welcome, " + user.getFullName(), 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            openMainMenu(user);
        } else {
            JOptionPane.showMessageDialog(this, 
                "Invalid username or password.", 
                "Login Error", 
                JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
        }
    }
    
    private void handleRegister(JTextField usernameField, JPasswordField passwordField) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String fullName = fullNameField.getText().trim();
        String address = addressField.getText().trim();
        
        if (username.isEmpty() || password.isEmpty() || email.isEmpty() || 
            phone.isEmpty() || fullName.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill in all required fields.", 
                "Registration Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Test database connection first
        if (!service.testDatabaseConnection()) {
            JOptionPane.showMessageDialog(this, 
                "Database connection failed. Please check your MySQL server and database configuration.", 
                "Connection Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        boolean success = service.registerUser(username, password, email, phone, fullName, address);
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Registration successful! You can now login with your credentials.", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            cardLayout.show(mainPanel, "login");
            // Clear register fields
            usernameField.setText("");
            passwordField.setText("");
            emailField.setText("");
            phoneField.setText("");
            fullNameField.setText("");
            addressField.setText("");
        } else {
            JOptionPane.showMessageDialog(this, 
                "Registration failed. Username or email might already exist.", 
                "Registration Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openMainMenu(User user) {
        this.dispose();
        new MainMenuFrame(user, service).setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
} 