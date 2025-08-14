package com.restaurant.ui;

import com.restaurant.model.*;
import com.restaurant.service.RestaurantService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class BookingHistoryFrame extends JFrame {
    private User currentUser;
    private RestaurantService restaurantService;
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    
    public BookingHistoryFrame(User user, RestaurantService service) {
        this.currentUser = user;
        this.restaurantService = service;
        initializeComponents();
        loadBookingHistory();
    }
    
    private void initializeComponents() {
        setTitle("Booking History - " + currentUser.getUsername());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel(new FlowLayout());
        JLabel titleLabel = new JLabel("Your Table Booking History");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        headerPanel.add(titleLabel);
        
        // Table
        String[] columnNames = {"Booking ID", "Table", "Date", "Time", "Party Size", "Status", "Action"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 6; // Only action column is editable
            }
        };
        bookingsTable = new JTable(tableModel);
        bookingsTable.setRowHeight(30);
        JScrollPane tableScrollPane = new JScrollPane(bookingsTable);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton refreshButton = new JButton("Refresh");
        JButton backButton = new JButton("Back to Main Menu");
        
        refreshButton.addActionListener(e -> loadBookingHistory());
        backButton.addActionListener(e -> goBack());
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(backButton);
        
        // Add components to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
    }
    
    private void loadBookingHistory() {
        tableModel.setRowCount(0);
        List<TableBooking> bookings = restaurantService.getBookingsByUserId(currentUser.getUserId());
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
        
        for (TableBooking booking : bookings) {
            JButton viewButton = new JButton("View Details");
            viewButton.addActionListener(e -> viewBookingDetails(booking));
            
            Object[] row = {
                booking.getBookingId(),
                booking.getTableNumber(),
                dateFormat.format(booking.getBookingDate()),
                timeFormat.format(booking.getBookingTime()),
                booking.getPartySize(),
                booking.getStatus(),
                viewButton
            };
            tableModel.addRow(row);
        }
        
        if (bookings.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No booking history found.", 
                "No Bookings", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void viewBookingDetails(TableBooking booking) {
        StringBuilder details = new StringBuilder();
        details.append("Booking Details:\n");
        details.append("=".repeat(40)).append("\n");
        details.append("Booking ID: ").append(booking.getBookingId()).append("\n");
        details.append("Table: ").append(booking.getTableNumber()).append("\n");
        details.append("Date: ").append(booking.getBookingDate()).append("\n");
        details.append("Time: ").append(booking.getBookingTime()).append("\n");
        details.append("Party Size: ").append(booking.getPartySize()).append("\n");
        details.append("Status: ").append(booking.getStatus()).append("\n");
        details.append("Created: ").append(booking.getCreatedAt()).append("\n");
        
        JTextArea textArea = new JTextArea(details.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 250));
        
        JOptionPane.showMessageDialog(this, scrollPane, 
            "Booking Details", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void goBack() {
        this.dispose();
        new MainMenuFrame(currentUser, restaurantService).setVisible(true);
    }
} 