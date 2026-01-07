package com.inventory.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.inventory.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps;

            // Choose table
            if (role.equals("admin")) {
                ps = con.prepareStatement("SELECT * FROM admin WHERE username=? AND password=?");
            } else {
                ps = con.prepareStatement("SELECT * FROM staff WHERE username=? AND password=?");
            }

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String category = rs.getString("category");

                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("role", role);
                session.setAttribute("category", category);

                // ********** FINAL FIXED PART **********

                // ADMIN → Redirect to servlet
                if (role.equals("admin")) {
                    response.sendRedirect(request.getContextPath() + "/AdminDashboard");
                    return;
                }

                // STAFF → Redirect to servlet
                if (role.equals("staff")) {
                    response.sendRedirect(request.getContextPath() + "/StaffDashboard");
                    return;
                }

                // ****************************************
            }

            // login failed
            response.sendRedirect("login.jsp?error=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.jsp?error=server");
        }
    }
}
