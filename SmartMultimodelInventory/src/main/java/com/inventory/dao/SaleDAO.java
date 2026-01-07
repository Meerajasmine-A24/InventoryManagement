package com.inventory.dao;

import com.inventory.model.Sale;
import java.sql.*;
import java.util.*;

public class SaleDAO {
    private Connection conn;

    public SaleDAO(Connection conn) {
        this.conn = conn;
    }

    // Fetch sales with optional filters
    public List<Sale> getSales(String search, String category, String startDate, String endDate) throws SQLException {
        List<Sale> list = new ArrayList<>();

        String sql = "SELECT s.id, p.product_name, s.quantity, s.total_price, s.category, s.sale_date " +
                     "FROM sales s JOIN products p ON s.product_id = p.id WHERE 1=1";

        List<Object> params = new ArrayList<>();

        // Search by product name (case-insensitive)
        if (search != null && !search.trim().isEmpty()) {
            sql += " AND LOWER(p.product_name) LIKE ?";
            params.add("%" + search.trim().toLowerCase() + "%");
        }

        // Category filter
        if (category != null && !category.trim().isEmpty() && !category.equalsIgnoreCase("all")) {
            sql += " AND LOWER(s.category) = ?";
            params.add(category.trim().toLowerCase());
        }

        // Date filters
        if (startDate != null && !startDate.trim().isEmpty()) {
            sql += " AND s.sale_date >= ?";
            params.add(startDate.trim());
        }
        if (endDate != null && !endDate.trim().isEmpty()) {
            sql += " AND s.sale_date <= ?";
            params.add(endDate.trim());
        }

        sql += " ORDER BY s.sale_date DESC";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Sale sale = new Sale();
                    sale.setId(rs.getInt("id"));
                    sale.setProductName(rs.getString("product_name"));
                    sale.setQuantity(rs.getInt("quantity"));
                    sale.setTotalPrice(rs.getDouble("total_price"));
                    sale.setCategory(rs.getString("category"));
                    sale.setSaleDate(rs.getString("sale_date"));
                    list.add(sale);
                }
            }
        }

        return list;
    }

    // Total revenue in optional date range
    public double getTotalRevenue(String startDate, String endDate) throws SQLException {
        String sql = "SELECT SUM(total_price) FROM sales WHERE 1=1";
        List<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.trim().isEmpty()) {
            sql += " AND sale_date >= ?";
            params.add(startDate.trim());
        }
        if (endDate != null && !endDate.trim().isEmpty()) {
            sql += " AND sale_date <= ?";
            params.add(endDate.trim());
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.size(); i++) ps.setObject(i + 1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getDouble(1) : 0;
            }
        }
    }

    // Total units sold in optional date range
    public int getUnitsSold(String startDate, String endDate) throws SQLException {
        String sql = "SELECT SUM(quantity) FROM sales WHERE 1=1";
        List<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.trim().isEmpty()) {
            sql += " AND sale_date >= ?";
            params.add(startDate.trim());
        }
        if (endDate != null && !endDate.trim().isEmpty()) {
            sql += " AND sale_date <= ?";
            params.add(endDate.trim());
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.size(); i++) ps.setObject(i + 1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }
}
