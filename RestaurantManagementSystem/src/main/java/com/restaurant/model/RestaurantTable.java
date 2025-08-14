package com.restaurant.model;

/**
 * RestaurantTable model class representing restaurant tables
 */
public class RestaurantTable {
    private int tableId;
    private int tableNumber;
    private int capacity;
    private String tableType; // "2-seater", "4-seater", "6-seater", "8-seater", "10-seater"
    private boolean isAvailable;
    private String location;
    
    // Default constructor
    public RestaurantTable() {}
    
    // Constructor with basic fields
    public RestaurantTable(int tableNumber, int capacity, String tableType) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.tableType = tableType;
        this.isAvailable = true;
        this.location = "Main Hall";
    }
    
    // Constructor with all fields
    public RestaurantTable(int tableId, int tableNumber, int capacity, String tableType, 
                         boolean isAvailable, String location) {
        this.tableId = tableId;
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.tableType = tableType;
        this.isAvailable = isAvailable;
        this.location = location;
    }
    
    // Getters and Setters
    public int getTableId() {
        return tableId;
    }
    
    public void setTableId(int tableId) {
        this.tableId = tableId;
    }
    
    public int getTableNumber() {
        return tableNumber;
    }
    
    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public String getTableType() {
        return tableType;
    }
    
    public void setTableType(String tableType) {
        this.tableType = tableType;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    // Helper methods
    public String getDisplayName() {
        return "Table " + tableNumber + " (" + tableType + ")";
    }
    
    public String getCapacityText() {
        return capacity + " persons";
    }
    
    public String getStatusText() {
        return isAvailable ? "🟢 Available" : "🔴 Occupied";
    }
    
    public String getLocationText() {
        return "📍 " + location;
    }
    
    public String getFullDescription() {
        return getDisplayName() + " - " + getCapacityText() + " - " + getLocationText();
    }
    
    @Override
    public String toString() {
        return getDisplayName();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        RestaurantTable table = (RestaurantTable) obj;
        return tableId == table.tableId && tableNumber == table.tableNumber;
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(tableId, tableNumber);
    }
} 