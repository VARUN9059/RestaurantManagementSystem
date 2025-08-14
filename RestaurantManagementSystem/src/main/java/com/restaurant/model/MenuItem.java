package com.restaurant.model;

import java.math.BigDecimal;

/**
 * MenuItem model class representing menu items
 */
public class MenuItem {
    private int itemId;
    private String itemName;
    private Category category;
    private BigDecimal price;
    private String description;
    private String imageUrl;
    private boolean isAvailable;
    private boolean isVegetarian;
    private boolean isSpicy;
    private int preparationTime; // in minutes
    
    // Default constructor
    public MenuItem() {}
    
    // Constructor with basic fields
    public MenuItem(String itemName, Category category, BigDecimal price, String description) {
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.description = description;
        this.isAvailable = true;
        this.preparationTime = 15;
    }
    
    // Constructor with all fields
    public MenuItem(int itemId, String itemName, Category category, BigDecimal price, 
                   String description, String imageUrl, boolean isAvailable, 
                   boolean isVegetarian, boolean isSpicy, int preparationTime) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.price = price;
        this.description = description;
        this.imageUrl = imageUrl;
        this.isAvailable = isAvailable;
        this.isVegetarian = isVegetarian;
        this.isSpicy = isSpicy;
        this.preparationTime = preparationTime;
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
    
    public Category getCategory() {
        return category;
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public boolean isVegetarian() {
        return isVegetarian;
    }
    
    public void setVegetarian(boolean vegetarian) {
        isVegetarian = vegetarian;
    }
    
    public boolean isSpicy() {
        return isSpicy;
    }
    
    public void setSpicy(boolean spicy) {
        isSpicy = spicy;
    }
    
    public int getPreparationTime() {
        return preparationTime;
    }
    
    public void setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime;
    }
    
    // Helper methods
    public String getFormattedPrice() {
        return "₹" + price.toString();
    }
    
    public String getPreparationTimeText() {
        return preparationTime + " mins";
    }
    
    public String getDietaryInfo() {
        StringBuilder info = new StringBuilder();
        if (isVegetarian) {
            info.append("🟢 Veg");
        } else {
            info.append("🔴 Non-Veg");
        }
        if (isSpicy) {
            info.append(" 🌶️ Spicy");
        }
        return info.toString();
    }
    
    @Override
    public String toString() {
        return itemName + " - " + getFormattedPrice();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MenuItem menuItem = (MenuItem) obj;
        return itemId == menuItem.itemId && itemName.equals(menuItem.itemName);
    }
    
    @Override
    public int hashCode() {
        return java.util.Objects.hash(itemId, itemName);
    }
} 