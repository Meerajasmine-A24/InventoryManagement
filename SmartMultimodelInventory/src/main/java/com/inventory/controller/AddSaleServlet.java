package com.inventory.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import com.inventory.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/AddSale")
public class AddSaleServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String category = (String) s.getAttribute("category");

        int productId = Integer.parseInt(req.getParameter("product_id"));
        int qty = Integer.parseInt(req.getParameter("quantity"));

        try (Connection con = DBConnection.getConnection()) {

            // Get product details
            PreparedStatement ps = con.prepareStatement(
                    "SELECT price, stock, category FROM products WHERE id=?");
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                resp.sendRedirect(req.getContextPath() + "/ViewProducts?err=notfound");
                return;
            }

            if (!category.equals(rs.getString("category"))) {
                resp.sendRedirect(req.getContextPath() + "/ViewProducts?err=blocked");
                return;
            }

            double price = rs.getDouble("price");
            int stock = rs.getInt("stock");

            if (qty <= 0 || qty > stock) {
                resp.sendRedirect(req.getContextPath() + "/ViewProducts?err=badqty");
                return;
            }

            double total = qty * price;

            con.setAutoCommit(false);

            // Insert sale with current timestamp
            PreparedStatement ins = con.prepareStatement(
                "INSERT INTO sales(product_id, quantity, total_price, category, sale_date) VALUES(?,?,?,?,NOW())");
            ins.setInt(1, productId);
            ins.setInt(2, qty);
            ins.setDouble(3, total);
            ins.setString(4, category);
            ins.executeUpdate();

            // Update product stock
            PreparedStatement upd = con.prepareStatement(
                "UPDATE products SET stock = stock - ? WHERE id=?");
            upd.setInt(1, qty);
            upd.setInt(2, productId);
            upd.executeUpdate();

            con.commit();
            resp.sendRedirect(req.getContextPath() + "/StaffDashboard?msg=Sale+added");

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/ViewProducts?err=server");
        }
    }
}
