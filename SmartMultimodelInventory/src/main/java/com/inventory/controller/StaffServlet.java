package com.inventory.controller;

import com.inventory.dao.StaffDAO;
import com.inventory.model.Staff;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/StaffServlet")
public class StaffServlet extends HttpServlet {

    private static final String CATEGORY = "grocery"; // fixed for grocery admin

    private boolean isAuthorized(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return false;
        String role = (String) session.getAttribute("role");
        String category = (String) session.getAttribute("category");
        String username = (String) session.getAttribute("username");
        return username != null && "admin".equals(role) && CATEGORY.equals(category);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) action = "list";

        StaffDAO dao = new StaffDAO();

        try {
            if ("edit".equals(action)) {
                String idStr = request.getParameter("id");
                if (idStr == null) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list");
                    return;
                }
                int id = Integer.parseInt(idStr);
                Staff s = dao.findById(id);
                if (s == null || !CATEGORY.equals(s.getCategory())) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=notfound");
                    return;
                }
                request.setAttribute("staff", s);
                request.getRequestDispatcher("/admin/edit-staff.jsp").forward(request, response);
                return;
            }

            // default list
            List<Staff> list = dao.listByCategory(CATEGORY);
            request.setAttribute("staffList", list);
            request.getRequestDispatcher("/admin/manage-staff.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/admin/manage-staff.jsp?err=db");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAuthorized(request)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "";

        StaffDAO dao = new StaffDAO();

        try {
            if ("add".equals(action)) {
                String username = request.getParameter("username");
                String password = request.getParameter("password");
                if (username == null || username.trim().isEmpty() ||
                    password == null || password.trim().isEmpty()) {
                    response.sendRedirect(request.getContextPath() + "/admin/add-staff.jsp?err=missing");
                    return;
                }
                boolean ok = dao.addStaff(username.trim(), password.trim(), CATEGORY);
                if (ok) {
                    // redirect to manage with success message
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&msg=added");
                } else {
                    response.sendRedirect(request.getContextPath() + "/admin/add-staff.jsp?err=failed");
                }
                return;
            }

            if ("update".equals(action)) {
                String idStr = request.getParameter("id");
                String username = request.getParameter("username");
                String password = request.getParameter("password"); // optional
                if (idStr == null || username == null || username.trim().isEmpty()) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=badrequest");
                    return;
                }
                int id = Integer.parseInt(idStr);
                Staff s = dao.findById(id);
                if (s == null || !CATEGORY.equals(s.getCategory())) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=notfound");
                    return;
                }
                boolean ok = dao.updateStaff(id, username.trim(), (password != null ? password.trim() : null));
                if (ok) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&msg=updated");
                } else {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=failed");
                }
                return;
            }

            if ("delete".equals(action)) {
                String idStr = request.getParameter("id");
                if (idStr == null) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=badrequest");
                    return;
                }
                int id = Integer.parseInt(idStr);
                Staff s = dao.findById(id);
                if (s == null || !CATEGORY.equals(s.getCategory())) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=notfound");
                    return;
                }
                boolean ok = dao.deleteStaff(id);
                if (ok) {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&msg=deleted");
                } else {
                    response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=failed");
                }
                return;
            }

            // fallback
            response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list");

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=db");
        }
    }
}
