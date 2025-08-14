package com.restaurant.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Payment model class representing payment transactions
 */
public class Payment {
    private int paymentId;
    private Order order;
    private BigDecimal amount;
    private String paymentMethod; // "cash", "card", "upi", "online", "wallet"
    private String paymentStatus; // "pending", "completed", "failed", "refunded"
    private String transactionId;
    private Timestamp paymentDate;
    
    // Default constructor
    public Payment() {
        this.paymentStatus = "pending";
    }
    
    // Constructor with basic fields
    public Payment(Order order, BigDecimal amount, String paymentMethod) {
        this();
        this.order = order;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }
    
    // Constructor with all fields
    public Payment(int paymentId, Order order, BigDecimal amount, String paymentMethod, 
                   String paymentStatus, String transactionId, Timestamp paymentDate) {
        this.paymentId = paymentId;
        this.order = order;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.transactionId = transactionId;
        this.paymentDate = paymentDate;
    }
    
    // Getters and Setters
    public int getPaymentId() {
        return paymentId;
    }
    
    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }
    
    public Order getOrder() {
        return order;
    }
    
    public void setOrder(Order order) {
        this.order = order;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
    
    public Timestamp getPaymentDate() {
        return paymentDate;
    }
    
    public void setPaymentDate(Timestamp paymentDate) {
        this.paymentDate = paymentDate;
    }
    
    // Helper methods
    public String getFormattedAmount() {
        return "₹" + amount.toString();
    }
    
    public String getPaymentMethodDisplay() {
        switch (paymentMethod.toLowerCase()) {
            case "cash": return "💵 Cash";
            case "card": return "💳 Card";
            case "upi": return "📱 UPI";
            case "online": return "🌐 Online";
            case "wallet": return "👛 Wallet";
            default: return paymentMethod;
        }
    }
    
    public String getPaymentStatusDisplay() {
        switch (paymentStatus.toLowerCase()) {
            case "pending": return "⏳ Pending";
            case "completed": return "✅ Completed";
            case "failed": return "❌ Failed";
            case "refunded": return "↩️ Refunded";
            default: return paymentStatus;
        }
    }
    
    public String getPaymentSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Payment #").append(paymentId);
        summary.append(" - ").append(getFormattedAmount());
        summary.append(" - ").append(getPaymentMethodDisplay());
        summary.append(" (").append(getPaymentStatusDisplay()).append(")");
        return summary.toString();
    }
    
    public boolean isSuccessful() {
        return "completed".equalsIgnoreCase(paymentStatus);
    }
    
    public boolean isPending() {
        return "pending".equalsIgnoreCase(paymentStatus);
    }
    
    public boolean isFailed() {
        return "failed".equalsIgnoreCase(paymentStatus);
    }
    
    public boolean isRefunded() {
        return "refunded".equalsIgnoreCase(paymentStatus);
    }
    
    @Override
    public String toString() {
        return getPaymentSummary();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Payment payment = (Payment) obj;
        return paymentId == payment.paymentId;
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(paymentId);
    }
} 