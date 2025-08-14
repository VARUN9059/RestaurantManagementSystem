package com.restaurant.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Order model class representing customer orders
 */
public class Order {
    private int orderId;
    private User user;
    private RestaurantTable table;
    private String orderType; // "dine-in", "takeaway", "delivery"
    private Timestamp orderDate;
    private BigDecimal totalAmount;
    private BigDecimal taxAmount;
    private BigDecimal discountAmount;
    private BigDecimal finalAmount;
    private String status; // "pending", "confirmed", "preparing", "ready", "served", "cancelled"
    private String specialInstructions;
    private Timestamp estimatedDeliveryTime;
    private List<OrderItem> orderItems;
    
    // Default constructor
    public Order() {
        this.orderItems = new ArrayList<>();
        this.totalAmount = BigDecimal.ZERO;
        this.taxAmount = BigDecimal.ZERO;
        this.discountAmount = BigDecimal.ZERO;
        this.finalAmount = BigDecimal.ZERO;
        this.status = "pending";
        this.orderType = "dine-in";
    }
    
    // Constructor with basic fields
    public Order(User user, String orderType) {
        this();
        this.user = user;
        this.orderType = orderType;
    }
    
    // Constructor with all fields
    public Order(int orderId, User user, RestaurantTable table, String orderType, 
                Timestamp orderDate, BigDecimal totalAmount, BigDecimal taxAmount, 
                BigDecimal discountAmount, BigDecimal finalAmount, String status, 
                String specialInstructions, Timestamp estimatedDeliveryTime) {
        this.orderId = orderId;
        this.user = user;
        this.table = table;
        this.orderType = orderType;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.taxAmount = taxAmount;
        this.discountAmount = discountAmount;
        this.finalAmount = finalAmount;
        this.status = status;
        this.specialInstructions = specialInstructions;
        this.estimatedDeliveryTime = estimatedDeliveryTime;
        this.orderItems = new ArrayList<>();
    }
    
    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }
    
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public RestaurantTable getTable() {
        return table;
    }
    
    public void setTable(RestaurantTable table) {
        this.table = table;
    }
    
    public String getOrderType() {
        return orderType;
    }
    
    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }
    
    public Timestamp getOrderDate() {
        return orderDate;
    }
    
    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public BigDecimal getTaxAmount() {
        return taxAmount;
    }
    
    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }
    
    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }
    
    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }
    
    public BigDecimal getFinalAmount() {
        return finalAmount;
    }
    
    public void setFinalAmount(BigDecimal finalAmount) {
        this.finalAmount = finalAmount;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getSpecialInstructions() {
        return specialInstructions;
    }
    
    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }
    
    public Timestamp getEstimatedDeliveryTime() {
        return estimatedDeliveryTime;
    }
    
    public void setEstimatedDeliveryTime(Timestamp estimatedDeliveryTime) {
        this.estimatedDeliveryTime = estimatedDeliveryTime;
    }
    
    public List<OrderItem> getOrderItems() {
        return orderItems;
    }
    
    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }
    
    // Helper methods
    public void addOrderItem(OrderItem orderItem) {
        if (orderItems == null) {
            orderItems = new ArrayList<>();
        }
        orderItems.add(orderItem);
        calculateTotals();
    }
    
    public void removeOrderItem(OrderItem orderItem) {
        if (orderItems != null) {
            orderItems.remove(orderItem);
            calculateTotals();
        }
    }
    
    public void calculateTotals() {
        if (orderItems == null) {
            totalAmount = BigDecimal.ZERO;
        } else {
            totalAmount = orderItems.stream()
                    .map(OrderItem::getTotalPrice)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        
        // Calculate tax (5% GST)
        taxAmount = totalAmount.multiply(new BigDecimal("0.05"));
        
        // Calculate final amount
        finalAmount = totalAmount.add(taxAmount).subtract(discountAmount);
    }
    
    public int getTotalItems() {
        if (orderItems == null) return 0;
        return orderItems.stream().mapToInt(OrderItem::getQuantity).sum();
    }
    
    public String getFormattedTotalAmount() {
        return "₹" + totalAmount.toString();
    }
    
    public String getFormattedFinalAmount() {
        return "₹" + finalAmount.toString();
    }
    
    public String getStatusDisplay() {
        switch (status.toLowerCase()) {
            case "pending": return "⏳ Pending";
            case "confirmed": return "✅ Confirmed";
            case "preparing": return "👨‍🍳 Preparing";
            case "ready": return "🍽️ Ready";
            case "served": return "✅ Served";
            case "cancelled": return "❌ Cancelled";
            default: return status;
        }
    }
    
    @Override
    public String toString() {
        return "Order #" + orderId + " - " + getFormattedFinalAmount() + " (" + status + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Order order = (Order) obj;
        return orderId == order.orderId;
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(orderId);
    }
} 