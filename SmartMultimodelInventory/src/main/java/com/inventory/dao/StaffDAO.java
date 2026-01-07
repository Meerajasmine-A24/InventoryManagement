package com.inventory.dao;

import com.inventory.model.Staff;
import com.inventory.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO {

    // List staff by category (e.g., "grocery")
    public List<Staff> listByCategory(String category) throws SQLException {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT id, username, password, category FROM staff WHERE category = ? ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Staff s = new Staff();
                    s.setId(rs.getInt("id"));
                    s.setUsername(rs.getString("username"));
                    s.setPassword(rs.getString("password"));
                    s.setCategory(rs.getString("category"));
                    list.add(s);
                }
            }
        }
        return list;
    }

    public Staff findById(int id) throws SQLException {
        String sql = "SELECT id, username, password, category FROM staff WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Staff s = new Staff();
                    s.setId(rs.getInt("id"));
                    s.setUsername(rs.getString("username"));
                    s.setPassword(rs.getString("password"));
                    s.setCategory(rs.getString("category"));
                    return s;
                }
            }
        }
        return null;
    }

    public boolean addStaff(String username, String password, String category) throws SQLException {
        String sql = "INSERT INTO staff (username, password, category) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password); // plain text to match existing DB; migrate to hash later
            ps.setString(3, category);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateStaff(int id, String username, String password) throws SQLException {
        if (password == null || password.trim().isEmpty()) {
            String sql = "UPDATE staff SET username = ? WHERE id = ?";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setInt(2, id);
                return ps.executeUpdate() > 0;
            }
        } else {
            String sql = "UPDATE staff SET username = ?, password = ? WHERE id = ?";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, username);
                ps.setString(2, password);
                ps.setInt(3, id);
                return ps.executeUpdate() > 0;
            }
        }
    }

    public boolean deleteStaff(int id) throws SQLException {
        String sql = "DELETE FROM staff WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
