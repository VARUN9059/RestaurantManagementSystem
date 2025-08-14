package com.restaurant.ui;

import com.restaurant.model.*;
import com.restaurant.service.RestaurantService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchFrame extends JFrame {
    private User currentUser;
    private RestaurantService restaurantService;
    private JTextField searchField;
    private JTable resultsTable;
    private DefaultTableModel tableModel;
    
    public SearchFrame(User user, RestaurantService service) {
        this.currentUser = user;
        this.restaurantService = service;
        initializeComponents();
    }
    
    private void initializeComponents() {
        setTitle("Search Items - " + currentUser.getUsername());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(700, 500);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout());
        JLabel searchLabel = new JLabel("Search Items:");
        searchField = new JTextField(30);
        JButton searchButton = new JButton("Search");
        JButton backButton = new JButton("Back to Main Menu");
        
        searchButton.addActionListener(e -> performSearch());
        backButton.addActionListener(e -> goBack());
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(backButton);
        
        // Results table
        String[] columnNames = {"Item Name", "Category", "Price", "Description"};
        tableModel = new DefaultTableModel(columnNames, 0);
        resultsTable = new JTable(tableModel);
        resultsTable.setRowHeight(25);
        JScrollPane tableScrollPane = new JScrollPane(resultsTable);
        
        // Add components to main panel
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        
        // Add enter key listener to search field
        searchField.addActionListener(e -> performSearch());
    }
    
    private void performSearch() {
        String searchTerm = searchField.getText().trim();
        
        if (searchTerm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search term.", 
                "Empty Search", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        List<Item> searchResults = restaurantService.searchItems(searchTerm);
        displaySearchResults(searchResults);
    }
    
    private void displaySearchResults(List<Item> items) {
        tableModel.setRowCount(0);
        
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No items found matching your search.", 
                "No Results", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        for (Item item : items) {
            Object[] row = {
                item.getItemName(),
                item.getCategoryName(),
                "₹" + String.format("%.2f", item.getPrice()),
                item.getDescription()
            };
            tableModel.addRow(row);
        }
        
        JOptionPane.showMessageDialog(this, 
            "Found " + items.size() + " item(s) matching your search.", 
            "Search Results", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void goBack() {
        this.dispose();
        new MainMenuFrame(currentUser, restaurantService).setVisible(true);
    }
} 