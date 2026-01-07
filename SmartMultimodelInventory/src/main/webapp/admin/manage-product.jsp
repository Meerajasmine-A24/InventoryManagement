<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.inventory.model.Product" %>
<%
    String username = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");
    String category = (String) session.getAttribute("category");
    if (username == null || role == null || !role.equals("admin") || category == null || !category.equals("grocery")) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<Product> list = (List<Product>) request.getAttribute("productList");
    String msg = request.getParameter("msg");
    String err = request.getParameter("err");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8"/>
<title>Manage Products — Grocery</title>
<style>
body { font-family: Arial; background:#f5f7fb; padding:20px; }
.card { background:#fff; padding:20px; border-radius:10px; box-shadow:0 6px 20px rgba(0,0,0,0.05);}
table { width:100%; border-collapse:collapse; margin-top:12px;}
th, td { padding:10px; border-bottom:1px solid #eee; text-align:left;}
button { padding:6px 10px; border-radius:6px; border:none; cursor:pointer; }
.btn-edit { background:#3b82f6; color:white; }
.btn-delete { background:#ef4444; color:white; }
.add-btn { background:#10b981; color:white; padding:8px 12px; border-radius:8px; border:none; }
.msg { padding:8px; border-radius:6px; margin-bottom:8px; }
.msg.ok { background:#e6ffed; color:#065f46; }
.msg.err { background:#ffebeb; color:#7f1d1d; }
.low-stock { color:#ff2b2b; font-weight:bold; }
</style>
</head>
<body>
<div class="card">
    <div style="display:flex;justify-content:space-between;align-items:center">
        <h2>Grocery Products — Manage</h2>
        <button class="add-btn" onclick="location.href='<%=request.getContextPath()%>/admin/add-product.jsp'">➕ Add Product</button>
    </div>

    <% if ("added".equals(msg)) { %>
        <div class="msg ok">Product added successfully.</div>
    <% } else if ("updated".equals(msg)) { %>
        <div class="msg ok">Product updated successfully.</div>
    <% } else if ("deleted".equals(msg)) { %>
        <div class="msg ok">Product removed successfully.</div>
    <% } else if ("db".equals(err)) { %>
        <div class="msg err">Database error. Check logs.</div>
    <% } else if ("notfound".equals(err)) { %>
        <div class="msg err">Product not found.</div>
    <% } else if ("failed".equals(err)) { %>
        <div class="msg err">Operation failed.</div>
    <% } %>

    <table>
        <thead>
            <tr>
                <th style="width:60px">ID</th>
                <th>Name</th>
                <th style="width:100px">Price</th>
                <th style="width:80px">Stock</th>
                <th style="width:80px">Low Stock</th>
                <th style="width:200px">Actions</th>
            </tr>
        </thead>
        <tbody>
            <%
                if (list != null && !list.isEmpty()) {
                    for (Product p : list) {
                        boolean lowStock = p.getStock() < p.getLowStockThreshold();
            %>
                <tr>
                    <td><%= p.getId() %></td>
                    <td><%= p.getProductName() %></td>
                    <td>₹ <%= p.getPrice() %></td>
                    <td><%= p.getStock() %></td>
                    <td class="<%= lowStock ? "low-stock" : "" %>"><%= p.getLowStockThreshold() %></td>
                    <td>
                        <button class="btn-edit" onclick="location.href='<%=request.getContextPath()%>/ProductServlet?action=edit&id=<%=p.getId()%>'">Edit</button>

                        <form action="<%=request.getContextPath()%>/ProductServlet" method="post" style="display:inline" onsubmit="return confirm('Delete product <%=p.getProductName()%>?');">
                            <input type="hidden" name="action" value="delete" />
                            <input type="hidden" name="id" value="<%=p.getId()%>" />
                            <button type="submit" class="btn-delete">Remove</button>
                        </form>
                    </td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr><td colspan="6">No products found.</td></tr>
            <% } %>
        </tbody>
    </table>
</div>
</body>
</html>
