<%@ page import="java.util.*, com.inventory.model.Sale" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>View Sales</title>
<style>
body { font-family: Arial; background: #f5f7fb; padding: 20px; }
.card { background: #fff; padding: 20px; border-radius: 12px; box-shadow: 0 6px 20px rgba(0,0,0,0.1); max-width: 900px; margin: auto; }
table { width: 100%; border-collapse: collapse; margin-top: 20px; }
th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
th { background: #28a745; color: white; }
.filter-box input, .filter-box select { padding: 10px; border-radius: 6px; border: 1px solid #ccc; margin-right: 10px; }
</style>
</head>
<body>

<div class="card">
<h2>📊 View Sales</h2>

<form method="get" action="SalesServlet" class="filter-box">
    <input type="text" name="search" placeholder="Search product..." value="<%= request.getParameter("search") != null ? request.getParameter("search") : "" %>" />
    <select name="category">
        <option value="all" <%= "all".equals(request.getParameter("category")) ? "selected" : "" %>>All Categories</option>
        <option value="grocery" <%= "grocery".equalsIgnoreCase(request.getParameter("category")) ? "selected" : "" %>>Grocery</option>
        <option value="electronics" <%= "electronics".equalsIgnoreCase(request.getParameter("category")) ? "selected" : "" %>>Electronics</option>
        <option value="clothing" <%= "clothing".equalsIgnoreCase(request.getParameter("category")) ? "selected" : "" %>>Clothing</option>
    </select>
    <label>From:</label>
    <input type="date" name="start_date" value="<%= request.getParameter("start_date") != null ? request.getParameter("start_date") : "" %>" />
    <label>To:</label>
    <input type="date" name="end_date" value="<%= request.getParameter("end_date") != null ? request.getParameter("end_date") : "" %>" />
    <button type="submit">Filter</button>
</form>

<p>Total Revenue: ₹ <%= request.getAttribute("revenue") %> | Units Sold: <%= request.getAttribute("units") %></p>

<table>
<tr>
    <th>Product</th>
    <th>Total Qty</th>
    <th>Total Revenue</th>
    <th>Date</th>
</tr>

<%
List<Sale> sales = (List<Sale>) request.getAttribute("sales");
if (sales != null && !sales.isEmpty()) {
    for (Sale s : sales) {
%>
<tr>
    <td><%= s.getProductName() %></td>
    <td><%= s.getQuantity() %></td>
    <td>₹ <%= s.getTotalPrice() %></td>
    <td><%= s.getSaleDate() %></td>
</tr>
<% 
    }
} else {
%>
<tr><td colspan="4" style="text-align:center;color:red;">No sales found</td></tr>
<% } %>

</table>
</div>

</body>
</html>
