<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.sql.*, java.util.*" %>
<%
    if (session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String category = (String) session.getAttribute("category");
    Double revenue = (Double) request.getAttribute("revenue");
    Integer units = (Integer) request.getAttribute("units");
    Integer lowStock = (Integer) request.getAttribute("lowStock");
    List<String> lowStockProducts = (List<String>) request.getAttribute("lowStockProducts");

    revenue = (revenue != null) ? revenue : 0.0;
    units = (units != null) ? units : 0;
    lowStock = (lowStock != null) ? lowStock : 0;
%>
<!DOCTYPE html>
<html>
<head>
    <title>Staff Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f5f5f5; margin:0; padding:0; }
        .header { background: #fff; padding: 15px 30px; display:flex; justify-content:space-between; align-items:center; border-bottom:1px solid #ddd; }
        .header h1 { color:#2ca02c; font-size:22px; }
        .header .logout { background:#ff4b5c; color:#fff; padding:8px 16px; border:none; border-radius:6px; cursor:pointer; text-decoration:none; }
        .sidebar { width:220px; background:#fff; padding:20px; border-radius:10px; margin:30px; float:left; }
        .sidebar a { display:flex; align-items:center; margin-bottom:15px; text-decoration:none; color:#333; padding:10px 12px; border-radius:6px; transition:background 0.2s; }
        .sidebar a:hover { background:#f0f0f0; }
        .sidebar a span { margin-left:8px; }
        .main-content { margin-left:280px; margin-top:30px; }
        .card-container { display:flex; gap:20px; flex-wrap:wrap; }
        .card { flex:1; min-width:200px; background:#fff; padding:20px; border-radius:10px; text-align:center; box-shadow:0 4px 8px rgba(0,0,0,0.05); }
        .card h3 { margin:0 0 10px 0; font-size:18px; color:#555; }
        .card p { font-size:24px; font-weight:bold; margin:0; }
        .card.low-stock { border:2px solid #ff4b5c; color:#ff4b5c; }
        .low-items { font-size:12px; color:#555; margin-top:5px; }
    </style>
</head>
<body>

<div class="header">
    <h1>SMIMS — <%= category %> Staff Dashboard</h1>
    <a class="logout" href="<%=request.getContextPath()%>/Logout">Logout</a>
</div>

<div class="sidebar">
    <a href="<%= request.getContextPath() %>/ViewProducts">🛒 <span>View Products & Add Sale</span></a>
</div>

<div class="main-content">
    <div class="card-container">
        <div class="card">
            <h3>Revenue Today</h3>
            <p>₹ <%= String.format("%.2f", revenue) %></p>
        </div>
        <div class="card">
            <h3>Units Sold (7 days)</h3>
            <p><%= units %></p>
        </div>
        <div class="card low-stock">
            <h3>Low Stock Items</h3>
            <p><%= lowStock %></p>
            <% if(lowStockProducts != null && !lowStockProducts.isEmpty()) { %>
                <div class="low-items">
                    Items: <%= String.join(", ", lowStockProducts) %>
                </div>
            <% } %>
        </div>
    </div>
</div>

</body>
</html>
