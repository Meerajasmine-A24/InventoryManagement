package com.inventory.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import com.inventory.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/groceryDashboard")
public class GroceryDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Connection con = DBConnection.getConnection();

            // 1. Revenue today
            PreparedStatement ps1 = con.prepareStatement(
                "SELECT IFNULL(SUM(total_amount),0) FROM sales WHERE shop='grocery' AND sale_date = CURDATE()"
            );
            ResultSet rs1 = ps1.executeQuery();
            rs1.next();
            request.setAttribute("revenue", rs1.getDouble(1));

            // 2. Units sold last 7 days
            PreparedStatement ps2 = con.prepareStatement(
                "SELECT IFNULL(SUM(quantity),0) FROM sales WHERE shop='grocery' AND sale_date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY)"
            );
            ResultSet rs2 = ps2.executeQuery();
            rs2.next();
            request.setAttribute("units", rs2.getInt(1));

            // 3. Low stock items
            PreparedStatement ps3 = con.prepareStatement(
                "SELECT COUNT(*) FROM products WHERE shop='grocery' AND quantity < min_quantity"
            );
            ResultSet rs3 = ps3.executeQuery();
            rs3.next();
            request.setAttribute("lowStock", rs3.getInt(1));

        } catch (Exception e) {
            e.printStackTrace();
        }

        RequestDispatcher rd = request.getRequestDispatcher("admin/grocery-admin-dashboard.jsp");
        rd.forward(request, response);
    }
}
