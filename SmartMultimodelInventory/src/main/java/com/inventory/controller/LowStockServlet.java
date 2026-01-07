package com.inventory.controller;

import com.inventory.model.Product;
import com.inventory.util.DBConnection;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/LowStock")
public class LowStockServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String category = (String) session.getAttribute("category");
        List<Product> lowStockProducts = new ArrayList<>();

        String sql = "SELECT id, product_name, stock, low_stock_threshold " +
                     "FROM products WHERE category=? AND stock <= low_stock_threshold " +
                     "ORDER BY stock ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setProductName(rs.getString("product_name"));
                p.setStock(rs.getInt("stock"));
                p.setLowStockThreshold(rs.getInt("low_stock_threshold"));
                lowStockProducts.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("err", "Server error occurred!");
        }

        // Always set the attribute to avoid null pointer in JSP
        req.setAttribute("lowStockProducts", lowStockProducts);
        RequestDispatcher rd = req.getRequestDispatcher("staff/staff-low-stock.jsp");
        rd.forward(req, resp);
    }
}
