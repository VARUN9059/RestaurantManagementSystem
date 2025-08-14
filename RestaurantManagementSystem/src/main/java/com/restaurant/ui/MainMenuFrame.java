package com.restaurant.ui;

import com.restaurant.model.User;
import com.restaurant.service.FoodOrderingService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main Menu Frame for Food Ordering System
 * Provides access to all system features
 */
public class MainMenuFrame extends JFrame {
    private User currentUser;
    private FoodOrderingService service;
    
    public MainMenuFrame(User user, FoodOrderingService service) {
        this.currentUser = user;
        this.service = service;
        initializeComponents();
        setupLayout();
        setupEventHandlers();
    }
    
    private void initializeComponents() {
        setTitle("Food Ordering System - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JPanel mainContentPanel = createMainContentPanel();
        add(mainContentPanel, BorderLayout.CENTER);
        
        // Footer
        JPanel footerPanel = createFooterPanel();
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(52, 58, 64));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        // Title
        JLabel titleLabel = new JLabel("🍽️ Food Ordering System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        // User info
        JLabel userLabel = new JLabel("👤 Welcome, " + currentUser.getFullName());
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);
        
        // Logout button
        JButton logoutButton = new JButton("🚪 Logout");
        logoutButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        logoutButton.setBackground(new Color(220, 53, 69));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        logoutButton.addActionListener(e -> handleLogout());
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(userLabel, BorderLayout.CENTER);
        panel.add(logoutButton, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createMainContentPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 20, 20));
        panel.setBackground(new Color(248, 249, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Menu & Order button
        JButton menuButton = createMenuButton("🍽️ View Menu & Order", "Browse our delicious menu and place orders", 
            e -> openMenuFrame());
        
        // Search button
        JButton searchButton = createMenuButton("🔍 Search Items", "Search for specific menu items", 
            e -> openSearchFrame());
        
        // Table Booking button
        JButton bookingButton = createMenuButton("📅 Book a Table", "Reserve a table for dining", 
            e -> openTableBookingFrame());
        
        // Order History button
        JButton historyButton = createMenuButton("📋 Order History", "View your past orders", 
            e -> openOrderHistoryFrame());
        
        // Booking History button
        JButton bookingHistoryButton = createMenuButton("📖 Booking History", "View your table reservations", 
            e -> openBookingHistoryFrame());
        
        // Profile button
        JButton profileButton = createMenuButton("👤 My Profile", "View and edit your profile", 
            e -> openProfileFrame());
        
        panel.add(menuButton);
        panel.add(searchButton);
        panel.add(bookingButton);
        panel.add(historyButton);
        panel.add(bookingHistoryButton);
        panel.add(profileButton);
        
        return panel;
    }
    
    private JButton createMenuButton(String title, String description, ActionListener action) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout());
        button.setBackground(new Color(255, 255, 255));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(222, 226, 230), 2),
            BorderFactory.createEmptyBorder(20, 15, 20, 15)
        ));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Title
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Description
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(108, 117, 125));
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 5));
        contentPanel.setBackground(new Color(255, 255, 255));
        contentPanel.add(titleLabel, BorderLayout.NORTH);
        contentPanel.add(descLabel, BorderLayout.CENTER);
        
        button.add(contentPanel);
        button.addActionListener(action);
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(240, 248, 255));
            }
            
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(255, 255, 255));
            }
        });
        
        return button;
    }
    
    private JPanel createFooterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(52, 58, 64));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // System status
        JLabel statusLabel = new JLabel("🟢 System Online");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(Color.WHITE);
        
        // Database connection status
        boolean dbConnected = service.testDatabaseConnection();
        JLabel dbStatusLabel = new JLabel(dbConnected ? "🟢 Database Connected" : "🔴 Database Disconnected");
        dbStatusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        dbStatusLabel.setForeground(Color.WHITE);
        
        // Help button
        JButton helpButton = new JButton("❓ Help");
        helpButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        helpButton.setBackground(new Color(108, 117, 125));
        helpButton.setForeground(Color.WHITE);
        helpButton.setFocusPainted(false);
        helpButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        helpButton.addActionListener(e -> showHelp());
        
        panel.add(statusLabel, BorderLayout.WEST);
        panel.add(dbStatusLabel, BorderLayout.CENTER);
        panel.add(helpButton, BorderLayout.EAST);
        
        return panel;
    }
    
    private void setupEventHandlers() {
        // Window close event
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                handleLogout();
            }
        });
    }
    
    private void openMenuFrame() {
        try {
            new MenuFrame(currentUser, service).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error opening menu: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openSearchFrame() {
        try {
            new SearchFrame(currentUser, service).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error opening search: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openTableBookingFrame() {
        try {
            new TableBookingFrame(currentUser, service).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error opening table booking: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openOrderHistoryFrame() {
        try {
            new OrderHistoryFrame(currentUser, service).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error opening order history: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openBookingHistoryFrame() {
        try {
            new BookingHistoryFrame(currentUser, service).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error opening booking history: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openProfileFrame() {
        try {
            new ProfileFrame(currentUser, service).setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error opening profile: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void handleLogout() {
        int choice = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Logout", 
            JOptionPane.YES_NO_OPTION);
        
        if (choice == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginFrame().setVisible(true);
        }
    }
    
    private void showHelp() {
        String helpText = """
            🍽️ Food Ordering System - Help
            
            📋 Available Features:
            
            🍽️ View Menu & Order
            - Browse menu by categories
            - Add items to cart
            - Place orders with payment
            
            🔍 Search Items
            - Search for specific menu items
            - Filter by price, dietary preferences
            
            📅 Book a Table
            - Reserve tables for dining
            - Select date, time, and party size
            
            📋 Order History
            - View all your past orders
            - Check order status and details
            
            📖 Booking History
            - View your table reservations
            - Cancel or modify bookings
            
            👤 My Profile
            - Update personal information
            - Change password
            
            💡 Tips:
            - Use the search feature to find specific items quickly
            - Book tables in advance for busy times
            - Check order history for reordering favorites
            """;
        
        JOptionPane.showMessageDialog(this, helpText, "Help", JOptionPane.INFORMATION_MESSAGE);
    }
} 