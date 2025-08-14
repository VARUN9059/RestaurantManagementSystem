package com.restaurant.ui;

import com.restaurant.model.*;
import com.restaurant.service.RestaurantService;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.sql.Time;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

public class TableBookingFrame extends JFrame {
    private User currentUser;
    private RestaurantService restaurantService;
    private JComboBox<Integer> tableComboBox;
    private JSpinner dateSpinner;
    private JSpinner timeSpinner;
    private JSpinner partySizeSpinner;
    
    public TableBookingFrame(User user, RestaurantService service) {
        this.currentUser = user;
        this.restaurantService = service;
        initializeComponents();
    }
    
    private void initializeComponents() {
        setTitle("Book a Table - " + currentUser.getUsername());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Table Booking Details"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Table selection
        JLabel tableLabel = new JLabel("Select Table:");
        tableComboBox = new JComboBox<>();
        loadAvailableTables();
        
        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(tableLabel, gbc);
        gbc.gridx = 1; formPanel.add(tableComboBox, gbc);
        
        // Date selection
        JLabel dateLabel = new JLabel("Select Date:");
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, 1); // Start from tomorrow
        SpinnerDateModel dateModel = new SpinnerDateModel(calendar.getTime(), 
            calendar.getTime(), null, Calendar.DAY_OF_MONTH);
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
        dateSpinner.setEditor(dateEditor);
        
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(dateLabel, gbc);
        gbc.gridx = 1; formPanel.add(dateSpinner, gbc);
        
        // Time selection
        JLabel timeLabel = new JLabel("Select Time:");
        Calendar timeCalendar = Calendar.getInstance();
        timeCalendar.set(Calendar.HOUR_OF_DAY, 18); // 6 PM
        timeCalendar.set(Calendar.MINUTE, 0);
        timeCalendar.set(Calendar.SECOND, 0);
        SpinnerDateModel timeModel = new SpinnerDateModel(timeCalendar.getTime(), 
            null, null, Calendar.MINUTE);
        timeSpinner = new JSpinner(timeModel);
        JSpinner.DateEditor timeEditor = new JSpinner.DateEditor(timeSpinner, "HH:mm");
        timeSpinner.setEditor(timeEditor);
        
        gbc.gridx = 0; gbc.gridy = 2; formPanel.add(timeLabel, gbc);
        gbc.gridx = 1; formPanel.add(timeSpinner, gbc);
        
        // Party size
        JLabel partyLabel = new JLabel("Party Size:");
        SpinnerNumberModel partyModel = new SpinnerNumberModel(2, 1, 10, 1);
        partySizeSpinner = new JSpinner(partyModel);
        
        gbc.gridx = 0; gbc.gridy = 3; formPanel.add(partyLabel, gbc);
        gbc.gridx = 1; formPanel.add(partySizeSpinner, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton bookButton = new JButton("Book Table");
        JButton backButton = new JButton("Back to Main Menu");
        
        bookButton.addActionListener(e -> bookTable());
        backButton.addActionListener(e -> goBack());
        
        buttonPanel.add(bookButton);
        buttonPanel.add(backButton);
        
        // Add components to main panel
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
    }
    
    private void loadAvailableTables() {
        // Get current date and time for checking availability
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, 1); // Tomorrow
        calendar.set(Calendar.HOUR_OF_DAY, 18); // 6 PM
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        
        Date date = new Date(calendar.getTimeInMillis());
        Time time = new Time(calendar.getTimeInMillis());
        int partySize = (Integer) partySizeSpinner.getValue();
        
        List<Integer> availableTables = restaurantService.getAvailableTables(date, time, partySize);
        
        tableComboBox.removeAllItems();
        for (Integer tableId : availableTables) {
            tableComboBox.addItem(tableId);
        }
        
        if (availableTables.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No tables available for the selected criteria. Please try different date/time or party size.", 
                "No Tables Available", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void bookTable() {
        if (tableComboBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "No tables available for booking.", 
                "No Tables", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Integer tableId = (Integer) tableComboBox.getSelectedItem();
        Date bookingDate = new Date(((java.util.Date) dateSpinner.getValue()).getTime());
        Time bookingTime = new Time(((java.util.Date) timeSpinner.getValue()).getTime());
        int partySize = (Integer) partySizeSpinner.getValue();
        
        // Create table booking
        TableBooking booking = new TableBooking(currentUser.getUserId(), tableId, 
                                              bookingDate, bookingTime, partySize);
        
        boolean success = restaurantService.createTableBooking(booking);
        
        if (success) {
            JOptionPane.showMessageDialog(this, 
                "Table booked successfully!\n" +
                "Booking ID: " + booking.getBookingId() + "\n" +
                "Table: " + tableId + "\n" +
                "Date: " + bookingDate + "\n" +
                "Time: " + bookingTime + "\n" +
                "Party Size: " + partySize, 
                "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
            
            // Clear form or go back to main menu
            goBack();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Failed to book table. Table might not be available for the selected time.", 
                "Booking Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void goBack() {
        this.dispose();
        new MainMenuFrame(currentUser, restaurantService).setVisible(true);
    }
} 