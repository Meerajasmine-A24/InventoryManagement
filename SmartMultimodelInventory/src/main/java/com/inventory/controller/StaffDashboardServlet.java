package com.inventory.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.inventory.util.DBConnection;

@WebServlet("/StaffDashboard")
public class StaffDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String category = (String) session.getAttribute("category");

        try (Connection con = DBConnection.getConnection()) {

            // Revenue today
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT IFNULL(SUM(total_price),0) FROM sales " +
                    "WHERE category=? AND sale_date = CURDATE()")) {
                ps.setString(1, category);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) req.setAttribute("revenue", rs.getDouble(1));
            }

            // Units sold last 7 days
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT IFNULL(SUM(quantity),0) FROM sales " +
                    "WHERE category=? AND sale_date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY)")) {
                ps.setString(1, category);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) req.setAttribute("units", rs.getInt(1));
            }

            // Low stock count
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT COUNT(*) FROM products WHERE category=? AND stock <= low_stock_threshold")) {
                ps.setString(1, category);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) req.setAttribute("lowStock", rs.getInt(1));
            }

            // Optional: fetch low stock product names
            List<String> lowStockProducts = new ArrayList<>();
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT product_name FROM products WHERE category=? AND stock <= low_stock_threshold")) {
                ps.setString(1, category);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    lowStockProducts.add(rs.getString("product_name"));
                }
            }
            req.setAttribute("lowStockProducts", lowStockProducts);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("err", "Server error");
        }

        RequestDispatcher rd = req.getRequestDispatcher("staff/staff-dashboard.jsp");
        rd.forward(req, resp);
    }
}
