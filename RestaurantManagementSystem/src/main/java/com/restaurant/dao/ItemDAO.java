package com.restaurant.dao;

import com.restaurant.model.Item;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {
    private DatabaseConnection dbConnection;
    
    public ItemDAO() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT i.*, c.category_name FROM items i " +
                    "JOIN categories c ON i.category_id = c.category_id " +
                    "WHERE i.is_available = true ORDER BY c.category_name, i.item_name";
        
        try (Connection conn = dbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Item item = new Item(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getInt("category_id"),
                    rs.getDouble("price"),
                    rs.getString("description"),
                    rs.getBoolean("is_available")
                );
                item.setCategoryName(rs.getString("category_name"));
                items.add(item);
            }
        } catch (SQLException e) {
            System.err.println("Error getting items: " + e.getMessage());
        }
        return items;
    }
    
    public List<Item> getItemsByCategory(int categoryId) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT i.*, c.category_name FROM items i " +
                    "JOIN categories c ON i.category_id = c.category_id " +
                    "WHERE i.category_id = ? AND i.is_available = true " +
                    "ORDER BY i.item_name";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, categoryId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Item item = new Item(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getInt("category_id"),
                    rs.getDouble("price"),
                    rs.getString("description"),
                    rs.getBoolean("is_available")
                );
                item.setCategoryName(rs.getString("category_name"));
                items.add(item);
            }
        } catch (SQLException e) {
            System.err.println("Error getting items by category: " + e.getMessage());
        }
        return items;
    }
    
    public List<Item> searchItems(String searchTerm) {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT i.*, c.category_name FROM items i " +
                    "JOIN categories c ON i.category_id = c.category_id " +
                    "WHERE (i.item_name LIKE ? OR i.description LIKE ? OR c.category_name LIKE ?) " +
                    "AND i.is_available = true " +
                    "ORDER BY c.category_name, i.item_name";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + searchTerm + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Item item = new Item(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getInt("category_id"),
                    rs.getDouble("price"),
                    rs.getString("description"),
                    rs.getBoolean("is_available")
                );
                item.setCategoryName(rs.getString("category_name"));
                items.add(item);
            }
        } catch (SQLException e) {
            System.err.println("Error searching items: " + e.getMessage());
        }
        return items;
    }
    
    public Item getItemById(int itemId) {
        String sql = "SELECT i.*, c.category_name FROM items i " +
                    "JOIN categories c ON i.category_id = c.category_id " +
                    "WHERE i.item_id = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, itemId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Item item = new Item(
                    rs.getInt("item_id"),
                    rs.getString("item_name"),
                    rs.getInt("category_id"),
                    rs.getDouble("price"),
                    rs.getString("description"),
                    rs.getBoolean("is_available")
                );
                item.setCategoryName(rs.getString("category_name"));
                return item;
            }
        } catch (SQLException e) {
            System.err.println("Error getting item by ID: " + e.getMessage());
        }
        return null;
    }
} 