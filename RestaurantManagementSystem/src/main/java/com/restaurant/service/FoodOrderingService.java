package com.restaurant.service;

import com.restaurant.dao.*;
import com.restaurant.model.*;
import java.sql.Timestamp;
import java.util.List;
import java.util.ArrayList;

/**
 * Main service class for Food Ordering System
 * Coordinates all business logic and database operations
 */
public class FoodOrderingService {
    private UserDAO userDAO;
    private CategoryDAO categoryDAO;
    private MenuItemDAO menuItemDAO;
    private OrderDAO orderDAO;
    private TableBookingDAO tableBookingDAO;
    private PaymentDAO paymentDAO;
    
    public FoodOrderingService() {
        this.userDAO = new UserDAO();
        this.categoryDAO = new CategoryDAO();
        this.menuItemDAO = new MenuItemDAO();
        this.orderDAO = new OrderDAO();
        this.tableBookingDAO = new TableBookingDAO();
        this.paymentDAO = new PaymentDAO();
    }
    
    // ==================== USER MANAGEMENT ====================
    
    /**
     * Authenticate user login
     * @param username username
     * @param password password
     * @return User object if authentication successful, null otherwise
     */
    public User authenticateUser(String username, String password) {
        return userDAO.authenticateUser(username, password);
    }
    
    /**
     * Register new user
     * @param username username
     * @param password password
     * @param email email
     * @param phone phone number
     * @param fullName full name
     * @param address address
     * @return true if registration successful, false otherwise
     */
    public boolean registerUser(String username, String password, String email, String phone, String fullName, String address) {
        // Check if username already exists
        if (userDAO.usernameExists(username)) {
            return false;
        }
        
        // Check if email already exists
        if (userDAO.emailExists(email)) {
            return false;
        }
        
        // Create new user
        User user = new User(username, password, email, phone, fullName);
        user.setAddress(address);
        
        return userDAO.registerUser(user);
    }
    
    /**
     * Update user information
     * @param user User object with updated information
     * @return true if update successful, false otherwise
     */
    public boolean updateUser(User user) {
        return userDAO.updateUser(user);
    }
    
    /**
     * Change user password
     * @param userId user ID
     * @param newPassword new password
     * @return true if password change successful, false otherwise
     */
    public boolean changePassword(int userId, String newPassword) {
        return userDAO.changePassword(userId, newPassword);
    }
    
    // ==================== MENU MANAGEMENT ====================
    
    /**
     * Get all active categories
     * @return List of active categories
     */
    public List<Category> getAllCategories() {
        return categoryDAO.getAllActiveCategories();
    }
    
    /**
     * Get menu items by category
     * @param categoryId category ID
     * @return List of menu items in the category
     */
    public List<MenuItem> getItemsByCategory(int categoryId) {
        return menuItemDAO.getItemsByCategory(categoryId);
    }
    
    /**
     * Search menu items
     * @param searchTerm search term
     * @return List of matching menu items
     */
    public List<MenuItem> searchItems(String searchTerm) {
        return menuItemDAO.searchItems(searchTerm);
    }
    
    /**
     * Get all available menu items
     * @return List of all available menu items
     */
    public List<MenuItem> getAllAvailableItems() {
        return menuItemDAO.getAllAvailableItems();
    }
    
    /**
     * Get vegetarian items
     * @return List of vegetarian menu items
     */
    public List<MenuItem> getVegetarianItems() {
        return menuItemDAO.getVegetarianItems();
    }
    
    /**
     * Get spicy items
     * @return List of spicy menu items
     */
    public List<MenuItem> getSpicyItems() {
        return menuItemDAO.getSpicyItems();
    }
    
    /**
     * Get items by price range
     * @param minPrice minimum price
     * @param maxPrice maximum price
     * @return List of menu items in price range
     */
    public List<MenuItem> getItemsByPriceRange(double minPrice, double maxPrice) {
        return menuItemDAO.getItemsByPriceRange(
            new java.math.BigDecimal(minPrice), 
            new java.math.BigDecimal(maxPrice)
        );
    }
    
    // ==================== ORDER MANAGEMENT ====================
    
    /**
     * Create new order
     * @param user user placing the order
     * @param orderType type of order (dine-in, takeaway, delivery)
     * @return Order object
     */
    public Order createOrder(User user, String orderType) {
        Order order = new Order(user, orderType);
        order.setOrderDate(new Timestamp(System.currentTimeMillis()));
        return order;
    }
    
    /**
     * Add item to order
     * @param order order to add item to
     * @param menuItem menu item to add
     * @param quantity quantity to add
     * @param specialInstructions special instructions for the item
     */
    public void addItemToOrder(Order order, MenuItem menuItem, int quantity, String specialInstructions) {
        OrderItem orderItem = new OrderItem(menuItem, quantity);
        orderItem.setSpecialInstructions(specialInstructions);
        order.addOrderItem(orderItem);
    }
    
    /**
     * Remove item from order
     * @param order order to remove item from
     * @param orderItem order item to remove
     */
    public void removeItemFromOrder(Order order, OrderItem orderItem) {
        order.removeOrderItem(orderItem);
    }
    
    /**
     * Place order
     * @param order order to place
     * @return true if order placed successfully, false otherwise
     */
    public boolean placeOrder(Order order) {
        return orderDAO.createOrder(order);
    }
    
    /**
     * Get user's order history
     * @param userId user ID
     * @return List of user's orders
     */
    public List<Order> getUserOrderHistory(int userId) {
        return orderDAO.getOrdersByUserId(userId);
    }
    
    /**
     * Get order by ID
     * @param orderId order ID
     * @return Order object if found, null otherwise
     */
    public Order getOrderById(int orderId) {
        return orderDAO.getOrderById(orderId);
    }
    
    /**
     * Update order status
     * @param orderId order ID
     * @param status new status
     * @return true if status update successful, false otherwise
     */
    public boolean updateOrderStatus(int orderId, String status) {
        return orderDAO.updateOrderStatus(orderId, status);
    }
    
    // ==================== TABLE BOOKING ====================
    
    /**
     * Get available tables
     * @return List of available tables
     */
    public List<RestaurantTable> getAvailableTables() {
        return tableBookingDAO.getAvailableTables();
    }
    
    /**
     * Create table booking
     * @param user user making the booking
     * @param table table to book
     * @param bookingDate booking date
     * @param bookingTime booking time
     * @param partySize party size
     * @param specialRequests special requests
     * @return true if booking created successfully, false otherwise
     */
    public boolean createTableBooking(User user, RestaurantTable table, java.sql.Date bookingDate, 
                                   java.sql.Time bookingTime, int partySize, String specialRequests) {
        TableBooking booking = new TableBooking(user, table, bookingDate, bookingTime, partySize);
        booking.setSpecialRequests(specialRequests);
        return tableBookingDAO.createBooking(booking);
    }
    
    /**
     * Get user's booking history
     * @param userId user ID
     * @return List of user's bookings
     */
    public List<TableBooking> getUserBookingHistory(int userId) {
        return tableBookingDAO.getBookingsByUserId(userId);
    }
    
    /**
     * Cancel table booking
     * @param bookingId booking ID
     * @return true if cancellation successful, false otherwise
     */
    public boolean cancelTableBooking(int bookingId) {
        return tableBookingDAO.updateBookingStatus(bookingId, "cancelled");
    }
    
    /**
     * Check table availability
     * @param tableId table ID
     * @param bookingDate booking date
     * @param bookingTime booking time
     * @return true if table is available, false otherwise
     */
    public boolean isTableAvailable(int tableId, java.sql.Date bookingDate, java.sql.Time bookingTime) {
        return tableBookingDAO.isTableAvailable(tableId, bookingDate, bookingTime);
    }
    
    // ==================== PAYMENT MANAGEMENT ====================
    
    /**
     * Process payment
     * @param order order to pay for
     * @param paymentMethod payment method
     * @return Payment object if successful, null otherwise
     */
    public Payment processPayment(Order order, String paymentMethod) {
        Payment payment = new Payment(order, order.getFinalAmount(), paymentMethod);
        payment.setPaymentDate(new Timestamp(System.currentTimeMillis()));
        
        if (paymentDAO.createPayment(payment)) {
            // Update order status to confirmed
            orderDAO.updateOrderStatus(order.getOrderId(), "confirmed");
            return payment;
        }
        return null;
    }
    
    /**
     * Get payment by order ID
     * @param orderId order ID
     * @return Payment object if found, null otherwise
     */
    public Payment getPaymentByOrderId(int orderId) {
        return paymentDAO.getPaymentByOrderId(orderId);
    }
    
    /**
     * Update payment status
     * @param paymentId payment ID
     * @param status new payment status
     * @return true if status update successful, false otherwise
     */
    public boolean updatePaymentStatus(int paymentId, String status) {
        return paymentDAO.updatePaymentStatus(paymentId, status);
    }
    
    // ==================== UTILITY METHODS ====================
    
    /**
     * Test database connection
     * @return true if connection successful, false otherwise
     */
    public boolean testDatabaseConnection() {
        return DatabaseConnection.getInstance().testConnection();
    }
    
    /**
     * Get system statistics
     * @return String containing system statistics
     */
    public String getSystemStatistics() {
        StringBuilder stats = new StringBuilder();
        stats.append("System Statistics:\n");
        stats.append("Categories: ").append(categoryDAO.getCategoryCount()).append("\n");
        stats.append("Menu Items: ").append(menuItemDAO.getItemCount()).append("\n");
        stats.append("Total Orders: ").append(orderDAO.getOrderCount()).append("\n");
        stats.append("Total Bookings: ").append(tableBookingDAO.getBookingCount()).append("\n");
        return stats.toString();
    }
} 