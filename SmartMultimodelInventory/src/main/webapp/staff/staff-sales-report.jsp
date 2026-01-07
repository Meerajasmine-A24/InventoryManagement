<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*, com.inventory.controller.StaffSalesReportServlet.Row" %>

<%
    List<Row> rows = (List<Row>) request.getAttribute("reportRows");
%>

<!DOCTYPE html>
<html>
<head>
<title>Sales Report</title>

<style>
body { font-family: Arial; background:#f5f5f5; margin:0; padding:0; }
.container { width:90%; margin:30px auto; background:#fff; padding:25px; border-radius:10px; }
table { width:100%; border-collapse:collapse; }
th, td { padding:12px; border-bottom:1px solid #ddd; }
th { background:#fafafa; text-align: center; /* Center align table headers for consistency */ }
/* --- New CSS Rule for Center Alignment --- */
table tr:not(:first-child) td {
    text-align: center;
}
/* ----------------------------------------- */
</style>

</head>
<body>
<div class="container">

<h2>7-Day Sales Report</h2>

<table>
<tr>
    <th>Date</th>
    <th>Total Sales (₹)</th>
    <th>Total Qty</th>
</tr>

<% if (rows != null) for (Row r : rows) { %>
<tr>
    <td><%= r.date %></td>
    <td>₹<%= r.total %></td>
    <td><%= r.qty %></td>
</tr>
<% } %>

</table>

</div>
</body>
</html>