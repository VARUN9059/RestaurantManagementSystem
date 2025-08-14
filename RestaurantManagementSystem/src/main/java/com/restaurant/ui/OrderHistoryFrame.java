package com.restaurant.ui;

import com.restaurant.model.*;
import com.restaurant.service.RestaurantService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class OrderHistoryFrame extends JFrame {
    private User currentUser;
    private RestaurantService restaurantService;
    private JTable ordersTable;
    private DefaultTableModel tableModel;
    
    public OrderHistoryFrame(User user, RestaurantService service) {
        this.currentUser = user;
        this.restaurantService = service;
        initializeComponents();
        loadOrderHistory();
    }
    
    private void initializeComponents() {
        setTitle("Order History - " + currentUser.getUsername());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new FlowLayout());
        JLabel titleLabel = new JLabel("Your Order History");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerPanel.add(titleLabel);
        
        // Table
        String[] columnNames = {"Order ID", "Table", "Date", "Total Amount", "Status", "Action"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // Only action column is editable
            }
        };
        ordersTable = new JTable(tableModel);
        ordersTable.setRowHeight(30);
        JScrollPane tableScrollPane = new JScrollPane(ordersTable);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshButton = new JButton("Refresh");
        JButton backButton = new JButton("Back to Main Menu");
        
        refreshButton.addActionListener(e -> loadOrderHistory());
        backButton.addActionListener(e -> goBack());
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);
        
        // Add components to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
    }
    
    private void loadOrderHistory() {
        tableModel.setRowCount(0);
        List<Order> orders = restaurantService.getOrdersByUserId(currentUser.getUserId());
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        
        for (Order order : orders) {
            JButton viewButton = new JButton("View Details");
            viewButton.addActionListener(e -> viewOrderDetails(order));
            
            Object[] row = {
                order.getOrderId(),
                order.getTableNumber(),
                dateFormat.format(order.getOrderDate()),
                "₹" + String.format("%.2f", order.getTotalAmount()),
                order.getStatus(),
                viewButton
            };
            tableModel.addRow(row);
        }
        
        if (orders.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No order history found.", 
                "No Orders", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void viewOrderDetails(Order order) {
        StringBuilder details = new StringBuilder();
        details.append("Order Details:\n");
        details.append("=".repeat(40)).append("\n");
        details.append("Order ID: ").append(order.getOrderId()).append("\n");
        details.append("Table: ").append(order.getTableNumber()).append("\n");
        details.append("Date: ").append(order.getOrderDate()).append("\n");
        details.append("Status: ").append(order.getStatus()).append("\n");
        details.append("Total Amount: ₹").append(String.format("%.2f", order.getTotalAmount())).append("\n");
        details.append("=".repeat(40)).append("\n");
        details.append("Items:\n");
        
        for (OrderItem item : order.getOrderItems()) {
            details.append(String.format("  %s x%d - ₹%.2f\n", 
                item.getItemName(), item.getQuantity(), item.getTotalPrice()));
        }
        
        JTextArea textArea = new JTextArea(details.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(this, scrollPane, 
            "Order Details", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void goBack() {
        this.dispose();
        new MainMenuFrame(currentUser, restaurantService).setVisible(true);
    }
} 