package com.inventory.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.inventory.util.DBConnection;

@WebServlet("/ViewProducts")
public class ViewProductsServlet extends HttpServlet {

    public static class Product {
        public int id;
        public String name;
        public double price;
        public int stock;
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String category = (String) session.getAttribute("category");
        List<Product> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT id, product_name, price, stock FROM products WHERE category=? ORDER BY id DESC")) {

            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();
                p.id = rs.getInt("id");
                p.name = rs.getString("product_name");
                p.price = rs.getDouble("price");
                p.stock = rs.getInt("stock");
                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("err", "Server error");
        }

        req.setAttribute("products", list);
        RequestDispatcher rd = req.getRequestDispatcher("staff/staff-products.jsp");
        rd.forward(req, resp);
    }
}
