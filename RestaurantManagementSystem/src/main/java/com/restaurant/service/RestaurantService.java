package com.restaurant.service;

import com.restaurant.dao.*;
import com.restaurant.model.*;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

public class RestaurantService {
    private UserDAO userDAO;
    private CategoryDAO categoryDAO;
    private ItemDAO itemDAO;
    private OrderDAO orderDAO;
    private TableBookingDAO tableBookingDAO;
    
    public RestaurantService() {
        this.userDAO = new UserDAO();
        this.categoryDAO = new CategoryDAO();
        this.itemDAO = new ItemDAO();
        this.orderDAO = new OrderDAO();
        this.tableBookingDAO = new TableBookingDAO();
    }
    
    // User Management
    public User authenticateUser(String username, String password) {
        return userDAO.authenticateUser(username, password);
    }
    
    public boolean registerUser(String username, String password, String email, String phone) {
        if (userDAO.isUsernameExists(username)) {
            return false;
        }
        return userDAO.registerUser(username, password, email, phone);
    }
    
    // Menu Management
    public List<Category> getAllCategories() {
        return categoryDAO.getAllCategories();
    }
    
    public List<Item> getAllItems() {
        return itemDAO.getAllItems();
    }
    
    public List<Item> getItemsByCategory(int categoryId) {
        return itemDAO.getItemsByCategory(categoryId);
    }
    
    public List<Item> searchItems(String searchTerm) {
        return itemDAO.searchItems(searchTerm);
    }
    
    public Item getItemById(int itemId) {
        return itemDAO.getItemById(itemId);
    }
    
    // Order Management
    public int createOrder(Order order) {
        return orderDAO.createOrder(order);
    }
    
    public List<Order> getOrdersByUserId(int userId) {
        return orderDAO.getOrdersByUserId(userId);
    }
    
    public Order getOrderById(int orderId) {
        return orderDAO.getOrderById(orderId);
    }
    
    public boolean updateOrderStatus(int orderId, String status) {
        return orderDAO.updateOrderStatus(orderId, status);
    }
    
    // Table Booking Management
    public boolean createTableBooking(TableBooking booking) {
        // Check if table is available
        if (!tableBookingDAO.isTableAvailable(booking.getTableId(), 
                                            booking.getBookingDate(), 
                                            booking.getBookingTime())) {
            return false;
        }
        return tableBookingDAO.createTableBooking(booking);
    }
    
    public List<TableBooking> getBookingsByUserId(int userId) {
        return tableBookingDAO.getBookingsByUserId(userId);
    }
    
    public List<Integer> getAvailableTables(Date date, Time time, int partySize) {
        return tableBookingDAO.getAvailableTables(date, time, partySize);
    }
    
    public boolean updateBookingStatus(int bookingId, String status) {
        return tableBookingDAO.updateBookingStatus(bookingId, status);
    }
    
    public TableBooking getBookingById(int bookingId) {
        return tableBookingDAO.getBookingById(bookingId);
    }
    
    // Payment Processing (simplified)
    public boolean processPayment(int orderId, double amount, String paymentMethod) {
        // In a real application, this would integrate with payment gateways
        // For now, we'll just return true to simulate successful payment
        System.out.println("Processing payment: Order #" + orderId + 
                         ", Amount: ₹" + amount + 
                         ", Method: " + paymentMethod);
        return true;
    }
} 