package com.restaurant.model;

public class Item {
    private int itemId;
    private String itemName;
    private int categoryId;
    private double price;
    private String description;
    private boolean isAvailable;
    private String categoryName; // For display purposes

    public Item() {}

    public Item(String itemName, int categoryId, double price, String description) {
        this.itemName = itemName;
        this.categoryId = categoryId;
        this.price = price;
        this.description = description;
        this.isAvailable = true;
    }

    public Item(int itemId, String itemName, int categoryId, double price, String description, boolean isAvailable) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.categoryId = categoryId;
        this.price = price;
        this.description = description;
        this.isAvailable = isAvailable;
    }

    // Getters and Setters
    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    @Override
    public String toString() {
        return String.format("%s - ₹%.2f", itemName, price);
    }
} 