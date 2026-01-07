package com.inventory.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.inventory.util.DBConnection;

@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if(session == null || !"admin".equals(session.getAttribute("role")) || !"grocery".equals(session.getAttribute("category"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String contextPath = request.getContextPath();

        String name = request.getParameter("product_name").trim();
        String category = request.getParameter("category").trim();
        String priceStr = request.getParameter("price").trim();
        String stockStr = request.getParameter("stock").trim();
        String thresholdStr = request.getParameter("low_stock_threshold").trim();

        if(name.isEmpty() || priceStr.isEmpty() || stockStr.isEmpty()) {
            response.sendRedirect(contextPath + "/admin/add-product.jsp?err=All required fields must be filled");
            return;
        }

        double price = 0;
        int stock = 0;
        int threshold = 10; // default

        try {
            price = Double.parseDouble(priceStr);
            stock = Integer.parseInt(stockStr);
            if(!thresholdStr.isEmpty()) threshold = Integer.parseInt(thresholdStr);
        } catch(NumberFormatException e) {
            response.sendRedirect(contextPath + "/admin/add-product.jsp?err=Invalid number format");
            return;
        }

        if(price <= 0 || stock < 0 || threshold < 0) {
            response.sendRedirect(contextPath + "/admin/add-product.jsp?err=Price/Stock/Threshold must be non-negative");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            // Optional: check for duplicate product name in the same category
            PreparedStatement check = con.prepareStatement("SELECT id FROM products WHERE product_name=? AND category=?");
            check.setString(1, name);
            check.setString(2, category);
            if(check.executeQuery().next()) {
                response.sendRedirect(contextPath + "/admin/add-product.jsp?err=Product already exists in this category");
                return;
            }

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO products (product_name, category, price, stock, low_stock_threshold) VALUES (?, ?, ?, ?, ?)"
            );
            ps.setString(1, name);
            ps.setString(2, category);
            ps.setDouble(3, price);
            ps.setInt(4, stock);
            ps.setInt(5, threshold);

            int rows = ps.executeUpdate();
            if(rows > 0) {
                response.sendRedirect(contextPath + "/admin/add-product.jsp?success=1");
            } else {
                response.sendRedirect(contextPath + "/admin/add-product.jsp?err=Failed to add product");
            }

        } catch(Exception e) {
            e.printStackTrace();
            response.sendRedirect(contextPath + "/admin/add-product.jsp?err=Server error occurred");
        }
    }
}
