package com.restaurant.dao;

import com.restaurant.model.MenuItem;
import com.restaurant.model.Category;
import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for MenuItem operations
 * Handles all database operations related to menu items
 */
public class MenuItemDAO {
    private DatabaseConnection dbConnection;
    private CategoryDAO categoryDAO;
    
    public MenuItemDAO() {
        this.dbConnection = DatabaseConnection.getInstance();
        this.categoryDAO = new CategoryDAO();
    }
    
    /**
     * Get all available menu items
     * @return List of available menu items
     */
    public List<MenuItem> getAllAvailableItems() {
        List<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE is_available = TRUE ORDER BY item_name";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                items.add(extractMenuItemFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting available menu items: " + e.getMessage());
        }
        return items;
    }
    
    /**
     * Get menu items by category
     * @param categoryId category ID
     * @return List of menu items in the category
     */
    public List<MenuItem> getItemsByCategory(int categoryId) {
        List<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE category_id = ? AND is_available = TRUE ORDER BY item_name";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, categoryId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    items.add(extractMenuItemFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting items by category: " + e.getMessage());
        }
        return items;
    }
    
    /**
     * Search menu items by name or description
     * @param searchTerm search term
     * @return List of matching menu items
     */
    public List<MenuItem> searchItems(String searchTerm) {
        List<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE (item_name LIKE ? OR description LIKE ?) AND is_available = TRUE ORDER BY item_name";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + searchTerm + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    items.add(extractMenuItemFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error searching menu items: " + e.getMessage());
        }
        return items;
    }
    
    /**
     * Get menu item by ID
     * @param itemId item ID
     * @return MenuItem object if found, null otherwise
     */
    public MenuItem getItemById(int itemId) {
        String sql = "SELECT * FROM menu_items WHERE item_id = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, itemId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractMenuItemFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting menu item by ID: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get vegetarian items only
     * @return List of vegetarian menu items
     */
    public List<MenuItem> getVegetarianItems() {
        List<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE is_vegetarian = TRUE AND is_available = TRUE ORDER BY item_name";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                items.add(extractMenuItemFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting vegetarian items: " + e.getMessage());
        }
        return items;
    }
    
    /**
     * Get spicy items only
     * @return List of spicy menu items
     */
    public List<MenuItem> getSpicyItems() {
        List<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE is_spicy = TRUE AND is_available = TRUE ORDER BY item_name";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                items.add(extractMenuItemFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting spicy items: " + e.getMessage());
        }
        return items;
    }
    
    /**
     * Get items by price range
     * @param minPrice minimum price
     * @param maxPrice maximum price
     * @return List of menu items in price range
     */
    public List<MenuItem> getItemsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        List<MenuItem> items = new ArrayList<>();
        String sql = "SELECT * FROM menu_items WHERE price BETWEEN ? AND ? AND is_available = TRUE ORDER BY price";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setBigDecimal(1, minPrice);
            pstmt.setBigDecimal(2, maxPrice);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    items.add(extractMenuItemFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting items by price range: " + e.getMessage());
        }
        return items;
    }
    
    /**
     * Add new menu item
     * @param item MenuItem object to add
     * @return true if addition successful, false otherwise
     */
    public boolean addMenuItem(MenuItem item) {
        String sql = "INSERT INTO menu_items (item_name, category_id, price, description, image_url, is_available, is_vegetarian, is_spicy, preparation_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, item.getItemName());
            pstmt.setInt(2, item.getCategory().getCategoryId());
            pstmt.setBigDecimal(3, item.getPrice());
            pstmt.setString(4, item.getDescription());
            pstmt.setString(5, item.getImageUrl());
            pstmt.setBoolean(6, item.isAvailable());
            pstmt.setBoolean(7, item.isVegetarian());
            pstmt.setBoolean(8, item.isSpicy());
            pstmt.setInt(9, item.getPreparationTime());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding menu item: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Update menu item
     * @param item MenuItem object with updated information
     * @return true if update successful, false otherwise
     */
    public boolean updateMenuItem(MenuItem item) {
        String sql = "UPDATE menu_items SET item_name = ?, category_id = ?, price = ?, description = ?, image_url = ?, is_available = ?, is_vegetarian = ?, is_spicy = ?, preparation_time = ? WHERE item_id = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, item.getItemName());
            pstmt.setInt(2, item.getCategory().getCategoryId());
            pstmt.setBigDecimal(3, item.getPrice());
            pstmt.setString(4, item.getDescription());
            pstmt.setString(5, item.getImageUrl());
            pstmt.setBoolean(6, item.isAvailable());
            pstmt.setBoolean(7, item.isVegetarian());
            pstmt.setBoolean(8, item.isSpicy());
            pstmt.setInt(9, item.getPreparationTime());
            pstmt.setInt(10, item.getItemId());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating menu item: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete menu item by ID
     * @param itemId item ID to delete
     * @return true if deletion successful, false otherwise
     */
    public boolean deleteMenuItem(int itemId) {
        String sql = "DELETE FROM menu_items WHERE item_id = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, itemId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting menu item: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Set item availability
     * @param itemId item ID
     * @param available true to make available, false to make unavailable
     * @return true if status change successful, false otherwise
     */
    public boolean setItemAvailability(int itemId, boolean available) {
        String sql = "UPDATE menu_items SET is_available = ? WHERE item_id = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setBoolean(1, available);
            pstmt.setInt(2, itemId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            System.err.println("Error setting item availability: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get item count
     * @return total number of menu items
     */
    public int getItemCount() {
        String sql = "SELECT COUNT(*) FROM menu_items";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error getting item count: " + e.getMessage());
        }
        return 0;
    }
    
    /**
     * Extract MenuItem object from ResultSet
     * @param rs ResultSet containing menu item data
     * @return MenuItem object
     * @throws SQLException if error reading from ResultSet
     */
    private MenuItem extractMenuItemFromResultSet(ResultSet rs) throws SQLException {
        MenuItem item = new MenuItem();
        item.setItemId(rs.getInt("item_id"));
        item.setItemName(rs.getString("item_name"));
        item.setPrice(rs.getBigDecimal("price"));
        item.setDescription(rs.getString("description"));
        item.setImageUrl(rs.getString("image_url"));
        item.setAvailable(rs.getBoolean("is_available"));
        item.setVegetarian(rs.getBoolean("is_vegetarian"));
        item.setSpicy(rs.getBoolean("is_spicy"));
        item.setPreparationTime(rs.getInt("preparation_time"));
        
        // Get category
        int categoryId = rs.getInt("category_id");
        Category category = categoryDAO.getCategoryById(categoryId);
        item.setCategory(category);
        
        return item;
    }
} 