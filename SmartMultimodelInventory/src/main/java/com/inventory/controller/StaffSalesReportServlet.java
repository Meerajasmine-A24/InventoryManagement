package com.inventory.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.inventory.util.DBConnection;

@SuppressWarnings("serial")
@WebServlet("/StaffSalesReport")
public class StaffSalesReportServlet extends HttpServlet {

    public static class Row {
        public Date date;
        public double total;
        public int qty;
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String category = (String) s.getAttribute("category");
        List<Row> rows = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT DATE(sale_date) sale_dt, SUM(total_price) total, SUM(quantity) qty " +
                     "FROM sales WHERE category=? AND sale_date >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
                     "GROUP BY DATE(sale_date) ORDER BY sale_dt")) {

            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Row r = new Row();
                r.date = rs.getDate("sale_dt");
                r.total = rs.getDouble("total");
                r.qty = rs.getInt("qty");
                rows.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("err", "Server error");
        }

        req.setAttribute("reportRows", rows);
        RequestDispatcher rd = req.getRequestDispatcher("staff/staff-sales-report.jsp");
        rd.forward(req, resp);
    }
}
