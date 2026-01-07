package com.inventory.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLIntegrityConstraintViolationException; 

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.inventory.util.DBConnection;

@WebServlet("/AddStaffServlet")
public class AddStaffServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // FIX: Use a context-relative path starting with '/'
    private static final String REDIRECT_PATH = "/admin/add-staff.jsp"; 

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Connection con = null;
        PreparedStatement ps = null;

        // Retrieve the application's context path once
        String contextPath = request.getContextPath();

        try {
            // 1. Retrieve parameters from the JSP form
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String role = request.getParameter("role"); // Maps to the 'category' column

            // Basic validation
            if (username == null || username.trim().isEmpty() || 
                password == null || password.trim().isEmpty() || 
                role == null || role.trim().isEmpty()) {
                
                response.sendRedirect(contextPath + REDIRECT_PATH + "?err=All fields are required.");
                return;
            }

            // 2. Database interaction
            con = DBConnection.getConnection();

            // SQL query to insert into staff (username, password, category)
            String sql = "INSERT INTO staff (username, password, category) VALUES (?, ?, ?)";

            ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);

            int rows = ps.executeUpdate();

            // 3. Redirection based on success/failure
            if (rows > 0) {
                // SUCCESS REDIRECT: Redirects correctly to display success message
                response.sendRedirect(contextPath + REDIRECT_PATH + "?success=1");
            } else {
                response.sendRedirect(contextPath + REDIRECT_PATH + "?err=Failed to add staff. Zero rows affected.");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            // Handles unique constraint violation (duplicate username)
            e.printStackTrace();
            response.sendRedirect(contextPath + REDIRECT_PATH + "?err=Username '" + request.getParameter("username") + "' already exists.");
        } catch (Exception e) {
            // General error handling
            e.printStackTrace();
            response.sendRedirect(contextPath + REDIRECT_PATH + "?err=A server error occurred. Check server logs.");
        } finally {
            // 4. Close database resources
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}