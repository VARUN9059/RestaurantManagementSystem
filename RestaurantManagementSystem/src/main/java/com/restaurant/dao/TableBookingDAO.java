package com.restaurant.dao;

import com.restaurant.model.TableBooking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TableBookingDAO {
    private DatabaseConnection dbConnection;
    
    public TableBookingDAO() {
        this.dbConnection = DatabaseConnection.getInstance();
    }
    
    public boolean createTableBooking(TableBooking booking) {
        String sql = "INSERT INTO table_bookings (user_id, table_id, booking_date, booking_time, party_size, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, booking.getUserId());
            pstmt.setInt(2, booking.getTableId());
            pstmt.setDate(3, booking.getBookingDate());
            pstmt.setTime(4, booking.getBookingTime());
            pstmt.setInt(5, booking.getPartySize());
            pstmt.setString(6, booking.getStatus());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    booking.setBookingId(rs.getInt(1));
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating table booking: " + e.getMessage());
        }
        return false;
    }
    
    public List<TableBooking> getBookingsByUserId(int userId) {
        List<TableBooking> bookings = new ArrayList<>();
        String sql = "SELECT tb.*, rt.table_number FROM table_bookings tb " +
                    "JOIN restaurant_tables rt ON tb.table_id = rt.table_id " +
                    "WHERE tb.user_id = ? ORDER BY tb.booking_date DESC, tb.booking_time DESC";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                TableBooking booking = new TableBooking(
                    rs.getInt("booking_id"),
                    rs.getInt("user_id"),
                    rs.getInt("table_id"),
                    rs.getDate("booking_date"),
                    rs.getTime("booking_time"),
                    rs.getInt("party_size"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at")
                );
                booking.setTableNumber(String.valueOf(rs.getInt("table_number")));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.err.println("Error getting bookings by user ID: " + e.getMessage());
        }
        return bookings;
    }
    
    public boolean isTableAvailable(int tableId, java.sql.Date date, java.sql.Time time) {
        String sql = "SELECT COUNT(*) FROM table_bookings " +
                    "WHERE table_id = ? AND booking_date = ? AND booking_time = ? AND status != 'cancelled'";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, tableId);
            pstmt.setDate(2, date);
            pstmt.setTime(3, time);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) == 0;
            }
        } catch (SQLException e) {
            System.err.println("Error checking table availability: " + e.getMessage());
        }
        return false;
    }
    
    public List<Integer> getAvailableTables(java.sql.Date date, java.sql.Time time, int partySize) {
        List<Integer> availableTables = new ArrayList<>();
        String sql = "SELECT rt.table_id FROM restaurant_tables rt " +
                    "WHERE rt.capacity >= ? AND rt.is_available = true " +
                    "AND rt.table_id NOT IN (" +
                    "    SELECT tb.table_id FROM table_bookings tb " +
                    "    WHERE tb.booking_date = ? AND tb.booking_time = ? AND tb.status != 'cancelled'" +
                    ") ORDER BY rt.capacity";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, partySize);
            pstmt.setDate(2, date);
            pstmt.setTime(3, time);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                availableTables.add(rs.getInt("table_id"));
            }
        } catch (SQLException e) {
            System.err.println("Error getting available tables: " + e.getMessage());
        }
        return availableTables;
    }
    
    public boolean updateBookingStatus(int bookingId, String status) {
        String sql = "UPDATE table_bookings SET status = ? WHERE booking_id = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, bookingId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating booking status: " + e.getMessage());
            return false;
        }
    }
    
    public TableBooking getBookingById(int bookingId) {
        String sql = "SELECT tb.*, rt.table_number FROM table_bookings tb " +
                    "JOIN restaurant_tables rt ON tb.table_id = rt.table_id " +
                    "WHERE tb.booking_id = ?";
        
        try (Connection conn = dbConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, bookingId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                TableBooking booking = new TableBooking(
                    rs.getInt("booking_id"),
                    rs.getInt("user_id"),
                    rs.getInt("table_id"),
                    rs.getDate("booking_date"),
                    rs.getTime("booking_time"),
                    rs.getInt("party_size"),
                    rs.getString("status"),
                    rs.getTimestamp("created_at")
                );
                booking.setTableNumber(String.valueOf(rs.getInt("table_number")));
                return booking;
            }
        } catch (SQLException e) {
            System.err.println("Error getting booking by ID: " + e.getMessage());
        }
        return null;
    }
} 