<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.sql.*, java.util.*" %>

<%
    List<Map<String,Object>> lowStock = new ArrayList<>();
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_db","username","password");
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products WHERE stock <= low_stock_threshold");

        while(rs.next()){
            Map<String,Object> p = new HashMap<>();
            p.put("id", rs.getInt("id"));
            p.put("name", rs.getString("product_name"));
            p.put("stock", rs.getInt("stock"));
            p.put("min_stock", rs.getInt("min_stock"));
            lowStock.add(p);
        }
    } catch(Exception e){ e.printStackTrace(); }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Low Stock Items</title>
    <style>
        body{ font-family: Arial; background:#f5f5f5; margin:0; padding:0; }
        .container{ margin:30px auto; background:#fff; padding:20px; border-radius:10px; width:90%; }
        table{ width:100%; border-collapse:collapse; }
        th,td{ padding:12px; border-bottom:1px solid #ddd; }
        th{ background:#fafafa; }
    </style>
</head>
<body>
<div class="container">
<h2>Low Stock Items</h2>
<table>
<tr><th>ID</th><th>Name</th><th>Stock</th><th>Minimum Stock</th></tr>
<% for(Map<String,Object> p : lowStock){ %>
<tr>
<td><%=p.get("id")%></td>
<td><%=p.get("name")%></td>
<td><%=p.get("stock")%></td>
<td><%=p.get("min_stock")%></td>
</tr>
<% } %>
</table>
</div>
</body>
</html>
