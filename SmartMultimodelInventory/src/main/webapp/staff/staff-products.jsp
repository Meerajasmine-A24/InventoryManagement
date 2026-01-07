<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.inventory.controller.ViewProductsServlet.Product" %>
<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    String msg = request.getParameter("msg");
    String err = request.getParameter("err");
%>
<!DOCTYPE html>
<html>

<head>
<title>Products — Add Sale</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: #e9eef5;
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: flex-start;
    }

    .container {
        background: #fff;
        margin-top: 40px;
        padding: 30px;
        width: 85%;
        max-width: 950px;
        border-radius: 12px;
        box-shadow: 0 0 15px rgba(0,0,0,0.12);
    }

    h2 {
        text-align: center;
        margin-bottom: 20px;
        font-size: 22px;
        color: #222;
        font-weight: bold;
        border-bottom: 2px solid #007bff;
        padding-bottom: 8px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 15px;
    }

    th, td {
        padding: 12px;
        border-bottom: 1px solid #ddd;
        text-align: center;
    }

    th {
        background: #f1f6fd;
        font-weight: bold;
    }

    .btn {
        padding: 6px 15px;
        background: #007bff;
        color: #fff;
        font-size: 14px;
        border: 0;
        cursor: pointer;
        border-radius: 6px;
    }

    .btn:hover {
        background: #005dc1;
    }

    input[type="number"] {
        width: 75px;
        padding: 6px;
        border-radius: 4px;
        border: 1px solid #aaa;
        text-align: center;
    }

    .alert {
        padding: 12px;
        border-radius: 8px;
        margin-bottom: 10px;
        text-align: center;
        font-weight: bold;
    }

    .success {
        background: #d4f8d4;
        color: #2b6b2b;
        border: 1px solid #64cb64;
    }

    .error {
        background: #ffd5d5;
        color: #821616;
        border: 1px solid #ff7777;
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

        <% if (products != null) for (Product p : products) { %>
        <tr>
            <td><%= p.id %></td>
            <td><%= p.name %></td>
            <td><%= p.price %></td>
            <td><%= p.stock %></td>

            <td>
                <form action="<%= request.getContextPath() %>/AddSale" method="post" style="display:flex; gap:8px; justify-content:center;">
                    <input type="hidden" name="product_id" value="<%= p.id %>">
                    <input type="number" name="quantity" min="1" required>
                    <button class="btn">Sell</button>
                </form>
            </td>
        </tr>
        <% } %>

    </table>

</div>

</body>
</html>
