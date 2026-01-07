<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Grocery Dashboard Report</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
            text-align: center;
        }
        .report-container {
            width: 100%;
            max-width: 1000px;
            margin: 0 auto 20px auto;
            border: 1px solid #ccc;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            background-color: #fff;
            border-radius: 8px;
            padding: 10px;
        }
        img {
            width: 100%;
            height: auto;
            border-radius: 5px;
        }
        h1 {
            color: #333;
            margin-bottom: 20px;
        }
        .download-btn {
            display: inline-block;
            margin-top: 15px;
            padding: 10px 20px;
            background-color: #0078D7;
            color: #fff;
            text-decoration: none;
            border-radius: 5px;
            font-weight: bold;
        }
        .download-btn:hover {
            background-color: #005a9e;
        }
    </style>
</head>
<body>

    <h1>Grocery Dashboard Report</h1>

    <div class="report-container">
        <img src="<%= request.getContextPath() %>/reports/GroceryDashboard.png" alt="Grocery Dashboard">
    </div>

    <a class="download-btn" href="<%= request.getContextPath() %>/reports/GroceryDashboard.png" target="_blank">
        Download Report
    </a>

</body>
</html>
