<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.inventory.model.Product" %>
<%
    String usernameSession = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");
    String category = (String) session.getAttribute("category");

    if (usernameSession == null || role == null || !role.equals("admin") ||
        category == null || !category.equals("grocery")) {

        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Product product = (Product) request.getAttribute("product");

    if (product == null) {
        response.sendRedirect(request.getContextPath() + "/ProductServlet?action=list&err=notfound");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8"/>
<title>Edit Product — Grocery</title>

<style>
    /* Critical Fix: Ensures padding doesn't increase element width, fixing misalignment */
    * {
        box-sizing: border-box;
    }

    body{
        font-family: "Segoe UI", Roboto, Arial, sans-serif;
        background:#f5f7fb;
        display:flex;
        justify-content:center;
        align-items:center;
        min-height:100vh;
        margin: 0;
    }
    .card{
        background:#fff;
        padding: 40px; /* Increased padding */
        border-radius: 15px;
        box-shadow: 0 10px 30px rgba(0,0,0,0.1);
        width:100%;
        max-width:450px;
    }
    h2{
        text-align:center;
        margin:0 0 30px 0;
        color: #28a745; /* Green accent */
        font-size: 26px;
        font-weight: 700;
    }
    label{
        display: block;
        margin-bottom: 8px;
        color: #555;
        font-weight: 600;
        font-size: 14px;
    }
    input{
        width:100%;
        padding: 14px; /* Consistent padding */
        margin-bottom: 20px; /* Consistent margin for spacing */
        border-radius: 10px;
        border:1px solid #d1d5db;
        font-size:15px;
        background: #fbfcfe;
        transition: 0.2s;
    }
    input:focus {
        border-color: #28a745;
        outline: none;
        box-shadow: 0 0 0 4px rgba(40, 167, 69, 0.15);
        background: #fff;
    }

    .btn {
        width: 100%;
        padding: 14px;
        border: none;
        border-radius: 10px;
        font-size: 16px;
        font-weight: 700;
        cursor: pointer;
        transition: 0.2s;
        margin-top: 10px;
    }

    .btn-primary {
        background: #2bbb4f;
        color: white;
        margin-bottom: 15px;
        box-shadow: 0 4px 12px rgba(43, 187, 79, 0.25);
    }
    .btn-primary:hover { 
        background:#239b42; 
        transform: translateY(-1px);
    }
    
    .btn-secondary {
        background: #e3e6eb;
        color: #333;
    }
    .btn-secondary:hover { 
        background: #d2d5da; 
        color: #000;
    }
</style>
</head>
<body>

<div class="card">
    <h2>✏️ Edit Product</h2>

    <form action="<%=request.getContextPath()%>/ProductServlet" method="post">

        <input type="hidden" name="action" value="update"/>
        <input type="hidden" name="id" value="<%=product.getId()%>"/>

        <label>Product Name</label>
        <input type="text" name="product_name" value="<%=product.getProductName()%>" required/>

        <label>Price</label>
        <input type="number" step="0.01" name="price" value="<%=product.getPrice()%>" required/>

        <label>Stock</label>
        <input type="number" name="stock" value="<%=product.getStock()%>" required/>

        <label>Low Stock Threshold</label>
        <input type="number" name="low_stock_threshold" value="<%=product.getLowStockThreshold()%>" required/>

        <button type="submit" class="btn btn-primary">Update Product</button>
        
        <button type="button" class="btn btn-secondary" 
            onclick="location.href='<%=request.getContextPath()%>/ProductServlet?action=list'">
            Cancel / Back to List
        </button>

    </form>
</div>

</body>
</html>