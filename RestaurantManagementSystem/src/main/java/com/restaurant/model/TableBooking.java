package com.restaurant.model;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

/**
 * TableBooking model class representing table reservations
 */
public class TableBooking {
    private int bookingId;
    private User user;
    private RestaurantTable table;
    private Date bookingDate;
    private Time bookingTime;
    private int partySize;
    private int durationHours;
    private String status; // "pending", "confirmed", "cancelled", "completed"
    private String specialRequests;
    private Timestamp createdAt;
    
    // Default constructor
    public TableBooking() {
        this.status = "pending";
        this.durationHours = 2;
    }
    
    // Constructor with basic fields
    public TableBooking(User user, RestaurantTable table, Date bookingDate, Time bookingTime, int partySize) {
        this();
        this.user = user;
        this.table = table;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.partySize = partySize;
    }
    
    // Constructor with all fields
    public TableBooking(int bookingId, User user, RestaurantTable table, Date bookingDate, 
                       Time bookingTime, int partySize, int durationHours, String status, 
                       String specialRequests, Timestamp createdAt) {
        this.bookingId = bookingId;
        this.user = user;
        this.table = table;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.partySize = partySize;
        this.durationHours = durationHours;
        this.status = status;
        this.specialRequests = specialRequests;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    public int getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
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
    
    public Date getBookingDate() {
        return bookingDate;
    }
    
    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }
    
    public Time getBookingTime() {
        return bookingTime;
    }
    
    public void setBookingTime(Time bookingTime) {
        this.bookingTime = bookingTime;
    }
    
    public int getPartySize() {
        return partySize;
    }
    
    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }
    
    public int getDurationHours() {
        return durationHours;
    }
    
    public void setDurationHours(int durationHours) {
        this.durationHours = durationHours;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getSpecialRequests() {
        return specialRequests;
    }
    
    public void setSpecialRequests(String specialRequests) {
        this.specialRequests = specialRequests;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    // Helper methods
    public String getFormattedDate() {
        if (bookingDate == null) return "Not set";
        return bookingDate.toString();
    }
    
    public String getFormattedTime() {
        if (bookingTime == null) return "Not set";
        return bookingTime.toString().substring(0, 5); // HH:MM format
    }
    
    public String getDateTimeDisplay() {
        return getFormattedDate() + " at " + getFormattedTime();
    }
    
    public String getPartySizeText() {
        return partySize + " person" + (partySize > 1 ? "s" : "");
    }
    
    public String getDurationText() {
        return durationHours + " hour" + (durationHours > 1 ? "s" : "");
    }
    
    public String getStatusDisplay() {
        switch (status.toLowerCase()) {
            case "pending": return "⏳ Pending";
            case "confirmed": return "✅ Confirmed";
            case "cancelled": return "❌ Cancelled";
            case "completed": return "✅ Completed";
            default: return status;
        }
    }
    
    public String getBookingSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Table ").append(table.getTableNumber());
        summary.append(" - ").append(getDateTimeDisplay());
        summary.append(" - ").append(getPartySizeText());
        summary.append(" (").append(getStatusDisplay()).append(")");
        return summary.toString();
    }
    
    public boolean isValidBooking() {
        return user != null && table != null && bookingDate != null && 
               bookingTime != null && partySize > 0 && partySize <= table.getCapacity();
    }
    
    @Override
    public String toString() {
        return "Booking #" + bookingId + " - " + getBookingSummary();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TableBooking booking = (TableBooking) obj;
        return bookingId == booking.bookingId;
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(bookingId);
    }
} 