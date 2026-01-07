package com.inventory.controller;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.inventory.util.DBConnection;
import com.inventory.model.Staff; // <--- IMPORT THE NEW CLASS HERE

@WebServlet("/ManageStaffServlet")
public class ManageStaffServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // 1. Authorization Check
        String username = (String) session.getAttribute("username");
        String role = (String) session.getAttribute("role");

        if (username == null || !"admin".equals(role)) {
            response.sendRedirect("login.jsp?error=notlogin");
            return;
        }

        // 2. Detect admin category (grocery, electronics, or clothing)
        String category = "";
        if (username.contains("grocery")) category = "grocery";
        else if (username.contains("electronics")) category = "electronics";
        else if (username.contains("clothing")) category = "clothing";

        List<Staff> staffList = new ArrayList<>();
        String error = null;

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            // 3. Database Operation
            con = DBConnection.getConnection();
            
            // Query to get staff only for this specific category
            String sql = "SELECT id, username, category FROM staff WHERE category = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, category);

            rs = ps.executeQuery();

            while (rs.next()) {
                // Create Staff object using the new separate class
                Staff s = new Staff(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("category")
                );
                staffList.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
            error = "Error loading staff: " + e.getMessage();
        } finally {
            // 4. Close resources to prevent memory leaks
            try { if (rs != null) rs.close(); } catch (SQLException e) { }
            try { if (ps != null) ps.close(); } catch (SQLException e) { }
            try { if (con != null) con.close(); } catch (SQLException e) { }
        }

        // 5. Send data to JSP
        request.setAttribute("staffList", staffList);
        request.setAttribute("category", category);
        request.setAttribute("error", error);

        // Forward to the JSP page
        RequestDispatcher rd = request.getRequestDispatcher("admin/manage-staff.jsp");
        rd.forward(request, response);
    }
}