<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String username = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");
    String category = (String) session.getAttribute("category");

    if (username == null || !"admin".equals(role) || !"grocery".equals(category)) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String err = request.getParameter("err");
    String success = request.getParameter("success");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Grocery Admin — Add Product</title>
<style>
/* --- ALIGNMENT FIX START --- */
:root {
    --bg: #f5f7fb;
    --card: #ffffff;
    --accent: #28a745;
    --muted: #6b7280;
    --shadow: 0 12px 32px rgba(20,20,50,0.08);
    --radius: 12px;
    font-family: "Segoe UI", Roboto, Arial, sans-serif;
}

/* This fixes the input width overflowing the container */
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    background: var(--bg);
    display: flex;
    justify-content: center;
    align-items: flex-start; /* items start from top */
    min-height: 100vh;
    padding: 60px 20px; /* Added side padding for mobile alignment */
}

.card {
    background: var(--card);
    padding: 40px;
    border-radius: var(--radius);
    box-shadow: var(--shadow);
    width: 100%;
    max-width: 480px; /* Slightly tighter width for better readability */
}

h2 {
    text-align: center;
    margin: 0 0 30px 0;
    color: #111;
    font-size: 26px;
    font-weight: 700;
}

label {
    display: block;
    margin-bottom: 8px;
    color: #444;
    font-weight: 600;
    font-size: 14px;
}

input[type="text"], 
input[type="number"] {
    width: 100%;
    padding: 12px 16px;
    margin-bottom: 22px;
    border-radius: 8px;
    border: 1px solid #d1d5db;
    font-size: 15px;
    background-color: #fbfbfb;
    transition: 0.2s ease-in-out;
}

input:focus {
    border-color: var(--accent);
    outline: none;
    background-color: #fff;
    box-shadow: 0 0 0 4px rgba(40,167,69,0.15);
}

button {
    width: 100%;
    padding: 14px;
    border: none;
    border-radius: 8px;
    background: var(--accent);
    color: white;
    font-size: 16px;
    font-weight: 700;
    cursor: pointer;
    transition: 0.2s ease-in-out;
    margin-top: 10px;
}

button:hover {
    background: #218838;
    transform: translateY(-1px);
}

.msg {
    padding: 14px;
    border-radius: 8px;
    margin-bottom: 25px;
    text-align: center;
    font-weight: 600;
    font-size: 14px;
}

.msg.err {
    background: #fee2e2;
    color: #991b1b;
    border: 1px solid #fca5a5;
}

.msg.ok {
    background: #dcfce7;
    color: #166534;
    border: 1px solid #86efac;
}
</style>

<script>
function validateForm() {
    const name = document.getElementById("product_name").value.trim();
    const price = document.getElementById("price").value.trim();
    const stock = document.getElementById("stock").value.trim();
    const threshold = document.getElementById("low_stock_threshold").value.trim();

    if(name === "" || price === "" || stock === "") {
        alert("Product Name, Price, and Stock are required!");
        return false;
    }
    if(isNaN(price) || price <= 0) { alert("Price must be a positive number!"); return false; }
    if(isNaN(stock) || stock < 0) { alert("Stock must be 0 or greater!"); return false; }
    if(threshold !== "" && (isNaN(threshold) || threshold < 0)) { alert("Low stock threshold must be 0 or greater!"); return false; }
    return true;
}
</script>
</head>
<body>
<div class="card">
    <h2>➕ Add Grocery Product</h2>

    <% if(success != null){ %>
        <div class="msg ok">Product added successfully!</div>
    <% } else if(err != null){ %>
        <div class="msg err"><%= err %></div>
    <% } %>

    <form action="<%=request.getContextPath()%>/AddProductServlet" method="post" onsubmit="return validateForm()">
        <label>Product Name</label>
        <input type="text" id="product_name" name="product_name" placeholder="Enter product name" required>

        <label>Price (₹)</label>
        <input type="number" id="price" name="price" placeholder="Enter price" step="0.01" required>

        <label>Stock Quantity</label>
        <input type="number" id="stock" name="stock" placeholder="Enter available stock" required>

        <label>Low Stock Threshold (default 10)</label>
        <input type="number" id="low_stock_threshold" name="low_stock_threshold" placeholder="Optional">

        <input type="hidden" name="category" value="grocery">

        <button type="submit">Add Product</button>
    </form>
</div>
</body>
</html>