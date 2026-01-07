package com.inventory.controller;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {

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
        if (action == null) action = "list";

        ProductDAO dao = new ProductDAO();

        try {
            if ("edit".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                Product p = dao.findById(id);
                if (p == null) {
                    response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&err=notfound");
                    return;
                }
                request.setAttribute("product", p);
                request.getRequestDispatcher("/admin/edit-product.jsp").forward(request, response);
                return;
            }

            // default list
            List<Product> list = dao.listByCategory(CATEGORY);
            request.setAttribute("productList", list);
            request.getRequestDispatcher("/admin/manage-product.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/admin/manage-product.jsp?err=db");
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

        ProductDAO dao = new ProductDAO();

        try {
            if ("add".equals(action)) {
                String name = request.getParameter("product_name");
                double price = Double.parseDouble(request.getParameter("price"));
                int stock = Integer.parseInt(request.getParameter("stock"));
                int lowStock = Integer.parseInt(request.getParameter("low_stock_threshold"));

                Product p = new Product();
                p.setProductName(name);
                p.setCategory(CATEGORY);
                p.setPrice(price);
                p.setStock(stock);
                p.setLowStockThreshold(lowStock);

                boolean ok = dao.addProduct(p);
                if (ok) response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&msg=added");
                else response.sendRedirect(request.getContextPath() + "/admin/manage-product.jsp?err=failed");
                return;
            }

            if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("product_name");
                double price = Double.parseDouble(request.getParameter("price"));
                int stock = Integer.parseInt(request.getParameter("stock"));
                int lowStock = Integer.parseInt(request.getParameter("low_stock_threshold"));

                Product p = new Product(id, name, CATEGORY, price, stock, lowStock);
                boolean ok = dao.updateProduct(p);
                if (ok) response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&msg=updated");
                else response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&err=failed");
                return;
            }

            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                boolean ok = dao.deleteProduct(id);
                if (ok) response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&msg=deleted");
                else response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&err=failed");
                return;
            }

            // fallback
            response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list");

        } catch (SQLException | NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&err=db");
        }
    }
}
