package com.restaurant;

import com.restaurant.ui.LoginFrame;
import javax.swing.*;

/**
 * Main application class for the Online Food Ordering System
 * This is the entry point of the application
 */
public class FoodOrderingApp {
    
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            System.err.println("Could not set system look and feel: " + e.getMessage());
        }
        
        // Start the application with login screen
        SwingUtilities.invokeLater(() -> {
            try {
                new LoginFrame().setVisible(true);
                System.out.println("Food Ordering System started successfully!");
            } catch (Exception e) {
                System.err.println("Error starting application: " + e.getMessage());
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, 
                    "Error starting application: " + e.getMessage(),
                    "Startup Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        });
    }
} 