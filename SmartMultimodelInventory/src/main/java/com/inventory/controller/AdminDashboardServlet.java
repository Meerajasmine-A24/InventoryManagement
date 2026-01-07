package com.inventory.controller;

import com.inventory.dao.DashboardDAO;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/AdminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String category = (String) session.getAttribute("category");
        if (category == null) category = "grocery"; // fallback

        DashboardDAO dao = new DashboardDAO();

        double revenue = dao.getTodayRevenue(category);
        int units = dao.getUnitsSoldLast7Days(category);
        int lowStock = dao.getLowStockCount(category);
        java.util.List<String> lowList = dao.getLowStockProducts(category);

        // debug print
        System.out.println("[AdminDashboardServlet] forwarding: revenue=" + revenue + " units=" + units + " lowStock=" + lowStock);

        request.setAttribute("revenue", revenue);
        request.setAttribute("units", units);
        request.setAttribute("lowStock", lowStock);
        request.setAttribute("lowStockProducts", lowList);

        RequestDispatcher rd = request.getRequestDispatcher("/admin/" + category + "-admin-dashboard.jsp");
        rd.forward(request, response);
    }
}
