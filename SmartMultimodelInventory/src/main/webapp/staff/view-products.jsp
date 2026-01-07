<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, com.inventory.controller.ViewProductsServlet.Product" %>

<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    String msg = request.getParameter("msg");
    String err = request.getParameter("err");
%>

<!DOCTYPE html>
<html>
<head>
<title>Products - Staff</title>

<style>
body {
    font-family: Arial;
    background: #eef2f3; 
    margin: 0; 
    padding: 0;
}

.container {
    width: 90%;
    margin: 30px auto;
    background: #fff;
    padding: 25px;
    border-radius: 12px;
    box-shadow: 0px 0px 10px rgba(0,0,0,0.08);
}

h2 {
    margin-bottom: 20px;
    font-size: 22px;
    color: #333;
}

/* PERFECT TABLE ALIGNMENT */
table {
    width: 100%;
    border-collapse: collapse;
    table-layout: fixed;
}

th, td {
    padding: 12px 10px;
    border-bottom: 1px solid #e3e3e3;
    font-size: 15px;
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
}



th {
    background: #fafafa;
    font-weight: bold;
    border-bottom: 2px solid #ddd;
}

/* Action area styling */
td:nth-child(5) form {
    display: inline-flex;
    justify-content: center;
    align-items: center;
    gap: 8px;
}

/* Input styling */
input[type="number"] {
    width: 55px;
    padding: 4px 6px;
    font-size: 14px;
    border: 1px solid #ccc;
    border-radius: 4px;
    text-align: right;
}

/* Buttons */
.btn {
    width: 55px;
    padding: 6px 0;
    background: #007bff;
    color: #fff;
    border-radius: 5px;
    border: none;
    cursor: pointer;
    font-size: 13px;
}

.btn:hover {
    background: #0066d4;
}

/* Alerts */
.alert {
    padding: 12px;
    border-radius: 6px;
    margin-bottom: 15px;
    font-size: 15px;
}
.success {
    background: #d4f8d4;
    border: 1px solid #a3e9a3;
}
.error {
    background: #ffd5d5;
    border: 1px solid #f99;
}

/* Row hover effect */
tr:hover td {
    background: #f7faff;
}
</style>
</head>

<body>
<div class="container">

<h2>Products — Add Sale</h2>

<% if (msg != null) { %>
    <div class="alert success"><%= msg %></div>
<% } %>
<% if (err != null) { %>
    <div class="alert error"><%= err %></div>
<% } %>

<table>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Price (₹)</th>
    <th>Stock</th>
    <th>Action</th>
</tr>

<%
if (products != null && !products.isEmpty()) {
    for (Product p : products) {
%>
<tr>
    <td><%= p.id %></td>
    <td><%= p.name %></td>
    <td><%= String.format("%.2f", p.price) %></td> <!-- Price formatted -->
    <td><%= p.stock %></td>
    <td>
        <form action="<%= request.getContextPath() %>/AddSale" method="post">
            <input type="hidden" name="product_id" value="<%= p.id %>">
            <input type="number" name="quantity" min="1" max="<%= p.stock %>" required>
            <button class="btn">Sell</button>
        </form>
    </td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="5" style="text-align: center;">No products available in your category.</td>
</tr>
<% } %>

</table>
</div>
</body>
</html>
