package com.restaurant.model;

import java.math.BigDecimal;

/**
 * OrderItem model class representing individual items in an order
 */
public class OrderItem {
    private int orderItemId;
    private Order order;
    private MenuItem menuItem;
    private int quantity;
    private BigDecimal pricePerUnit;
    private BigDecimal totalPrice;
    private String specialInstructions;
    
    // Default constructor
    public OrderItem() {}
    
    // Constructor with basic fields
    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.pricePerUnit = menuItem.getPrice();
        calculateTotalPrice();
    }
    
    // Constructor with all fields
    public OrderItem(int orderItemId, Order order, MenuItem menuItem, int quantity, 
                    BigDecimal pricePerUnit, BigDecimal totalPrice, String specialInstructions) {
        this.orderItemId = orderItemId;
        this.order = order;
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.totalPrice = totalPrice;
        this.specialInstructions = specialInstructions;
    }
    
    // Getters and Setters
    public int getOrderItemId() {
        return orderItemId;
    }
    
    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }
    
    public Order getOrder() {
        return order;
    }
    
    public void setOrder(Order order) {
        this.order = order;
    }
    
    public MenuItem getMenuItem() {
        return menuItem;
    }
    
    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
        if (menuItem != null) {
            this.pricePerUnit = menuItem.getPrice();
            calculateTotalPrice();
        }
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        calculateTotalPrice();
    }
    
    public BigDecimal getPricePerUnit() {
        return pricePerUnit;
    }
    
    public void setPricePerUnit(BigDecimal pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
        calculateTotalPrice();
    }
    
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
    
    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
    
    public String getSpecialInstructions() {
        return specialInstructions;
    }
    
    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }
    
    // Helper methods
    private void calculateTotalPrice() {
        if (pricePerUnit != null && quantity > 0) {
            this.totalPrice = pricePerUnit.multiply(new BigDecimal(quantity));
        } else {
            this.totalPrice = BigDecimal.ZERO;
        }
    }
    
    public String getFormattedPricePerUnit() {
        return "₹" + pricePerUnit.toString();
    }
    
    public String getFormattedTotalPrice() {
        return "₹" + totalPrice.toString();
    }
    
    public String getDisplayText() {
        StringBuilder display = new StringBuilder();
        display.append(menuItem.getItemName());
        display.append(" x").append(quantity);
        display.append(" - ").append(getFormattedTotalPrice());
        
        if (specialInstructions != null && !specialInstructions.trim().isEmpty()) {
            display.append(" (Note: ").append(specialInstructions).append(")");
        }
        
        return display.toString();
    }
    
    public String getShortDisplayText() {
        return menuItem.getItemName() + " x" + quantity + " - " + getFormattedTotalPrice();
    }
    
    @Override
    public String toString() {
        return getDisplayText();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderItem orderItem = (OrderItem) obj;
        return orderItemId == orderItem.orderItemId;
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(orderItemId);
    }
} 