package com.inventory.controller;

import com.inventory.dao.SaleDAO;
import com.inventory.model.Sale;
import com.inventory.util.DBConnection;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@SuppressWarnings("serial")
@WebServlet("/SalesServlet")
public class SalesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String search = req.getParameter("search");
        String category = req.getParameter("category"); // optional
        String start = req.getParameter("start_date");
        String end = req.getParameter("end_date");

        try (Connection conn = DBConnection.getConnection()) {
            SaleDAO dao = new SaleDAO(conn);

            // Fetch sales
            List<Sale> sales = dao.getSales(search, category, start, end);
            double revenue = dao.getTotalRevenue(start, end);
            int units = dao.getUnitsSold(start, end);

            System.out.println("Sales fetched: " + sales.size());

            req.setAttribute("sales", sales);
            req.setAttribute("revenue", revenue);
            req.setAttribute("units", units);

            req.getRequestDispatcher("/admin/view-sales.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.getWriter().println("Error loading sales!");
        }
    }
}
