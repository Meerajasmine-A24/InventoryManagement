package com.inventory.dao;

import com.inventory.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DashboardDAO {

    public double getTodayRevenue(String category) {
        double revenue = 0.0;
        String sql = "SELECT COALESCE(SUM(total_price),0) FROM sales " +
                     "WHERE DATE(sale_date) = CURDATE() AND category = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) revenue = rs.getDouble(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("[DashboardDAO] getTodayRevenue(" + category + ") = " + revenue);
        return revenue;
    }

    public int getUnitsSoldLast7Days(String category) {
        int units = 0;
        String sql = "SELECT COALESCE(SUM(quantity),0) FROM sales " +
                     "WHERE sale_date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) AND category = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) units = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("[DashboardDAO] getUnitsSoldLast7Days(" + category + ") = " + units);
        return units;
    }

    public int getLowStockCount(String category) {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM products WHERE stock < 10 AND category = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) count = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("[DashboardDAO] getLowStockCount(" + category + ") = " + count);
        return count;
    }

    public List<String> getLowStockProducts(String category) {
        List<String> list = new ArrayList<>();
        String sql = "SELECT product_name, stock FROM products WHERE stock < 10 AND category = ? ORDER BY stock ASC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String name = rs.getString("product_name");
                    int stock = rs.getInt("stock");
                    list.add(name + " (stock: " + stock + ")");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("[DashboardDAO] getLowStockProducts(" + category + ") = " + list);
        return list;
    }
}
