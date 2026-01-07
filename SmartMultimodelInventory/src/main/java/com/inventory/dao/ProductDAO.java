package com.inventory.dao;

import com.inventory.model.Product;
import com.inventory.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    // List all products by category
	public List<Product> listByCategory(String category) throws SQLException {
	    List<Product> list = new ArrayList<>();
	    String sql = "SELECT * FROM products WHERE LOWER(category) = LOWER(?)";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, category.trim());

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Product p = new Product(
	                    rs.getInt("id"),
	                    rs.getString("product_name"),
	                    rs.getString("category"),
	                    rs.getDouble("price"),
	                    rs.getInt("stock"),
	                    rs.getInt("low_stock_threshold")
	            );
	            list.add(p);
	        }
	    }
	    return list;
	}


    // Add a product
    public boolean addProduct(Product p) throws SQLException {
        String sql = "INSERT INTO products (product_name, category, price, stock, low_stock_threshold) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStock());
            ps.setInt(5, p.getLowStockThreshold());
            return ps.executeUpdate() > 0;
        }
    }

    // Find product by ID
    public Product findById(int id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Product(
                        rs.getInt("id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock"),
                        rs.getInt("low_stock_threshold")
                );
            }
        }
        return null;
    }

    // Update product
    public boolean updateProduct(Product p) throws SQLException {
        String sql = "UPDATE products SET product_name=?, price=?, stock=?, low_stock_threshold=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getProductName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getLowStockThreshold());
            ps.setInt(5, p.getId());
            return ps.executeUpdate() > 0;
        }
    }

    // Delete product
    public boolean deleteProduct(int id) throws SQLException {
        String sql = "DELETE FROM products WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
    
 // List all low stock products by category
    public List<Product> listLowStockByCategory(String category) throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE LOWER(category) = LOWER(?) AND stock <= low_stock_threshold";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category.trim());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product(
                    rs.getInt("id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("stock"),
                    rs.getInt("low_stock_threshold")
                );
                list.add(p);
            }
        }
        return list;
    }

}