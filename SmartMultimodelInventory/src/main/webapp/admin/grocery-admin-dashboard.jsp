<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8" />
<title>Grocery Admin - Dashboard</title>

<style>
    :root{
        --bg:#f5f7fb;
        --card:#ffffff;
        --accent:#28a745;
        --muted:#6b7280;
        --shadow:0 12px 32px rgba(20,20,50,0.10);
        --radius:16px;
        font-family: "Segoe UI", Roboto, Arial, sans-serif;
    }

    body{margin:0;background:var(--bg);color:#222}

    header{
        height:80px;background:white;display:flex;align-items:center;
        justify-content:space-between;padding:0 30px;
        box-shadow:0 3px 9px rgba(0,0,0,0.05);
    }

    .brand{
        font-weight:800;
        color:var(--accent);
        font-size:22px;
        letter-spacing:0.5px;
    }
    .top-right{display:flex;gap:18px;align-items:center}
    .user-box{font-size:15px;color:var(--muted)}

    .container{display:flex;gap:28px;padding:30px}

    /* SIDEBAR */
    nav.sidebar{
        width:245px;background:var(--card);
        padding:22px;border-radius:var(--radius);
        box-shadow:var(--shadow);
        height:calc(100vh - 170px);
    }
    nav .item{
        padding:14px 12px;border-radius:10px;
        color:#333;
        display:flex;align-items:center;gap:12px;
        margin-bottom:10px;text-decoration:none;
        font-size:16px;font-weight:600;
    }
    nav .item:hover{
        background:#e8fdeb;
        color:var(--accent);
        cursor:pointer;
    }

    /* MAIN AREA */
    main.content{flex:1}

    /* BIG CENTER STATS */
    .stats-box{
        display:flex;
        justify-content:center;
        gap:30px;
        margin-bottom:35px;
        margin-top:10px;
    }

    .stat{
        width:260px;
        background:white;
        box-shadow:var(--shadow);
        padding:24px;
        border-radius:16px;
        text-align:center;
    }
    .stat .n{
        font-size:34px;
        font-weight:800;
        color:#111;
        margin-bottom:6px;
    }
    .stat .l{
        color:var(--muted);
        font-size:15px;
    }

    /* Special highlight for Low Stock */
    .stat.low{
        border:2px solid #ff4d4d;
        background:#fff5f5;
    }
    .stat.low .n{color:#ff2b2b}

    /* FOOTER */
    footer{
        padding:20px;text-align:center;
        color:var(--muted);font-size:14px;margin-top:40px;
    }
</style>

<script>
    function go(path){ window.location.href = path; }
</script>

</head>
<body>

<header>
    <div class="brand">SMIMS — Grocery Admin</div>

    <div class="top-right">
        <div class="user-box">Welcome, <strong><%= username %></strong></div>
<button class="btn"
        style="background:#ef4444;color:white;padding:10px 16px;border:none;
        border-radius:10px;font-size:15px;font-weight:600;cursor:pointer"
        onclick="go('<%=request.getContextPath()%>/Logout')">
    Logout
</button>

    </div>
</header>

<div class="container">

    <!-- SIDEBAR -->
 <nav class="sidebar">

    <div class="item" onclick="go('<%=request.getContextPath()%>/admin/add-staff.jsp')">
        ➕ Add Staff
    </div>

    <div class="item" onclick="go('<%=request.getContextPath()%>/StaffServlet?action=list')">
        👥 Manage Staff
    </div>

    <div class="item" onclick="go('<%=request.getContextPath()%>/admin/add-product.jsp')">
        ➕ Add Product
    </div>

    <!-- ⭐ FIXED: NOW USES SERVLET ⭐ -->
    <div class="item" onclick="go('<%=request.getContextPath()%>/ProductServlet?action=list')">
        📦 Manage Products
    </div>

    <div class="item" onclick="go('<%=request.getContextPath()%>/SalesServlet')">
    💸 View Sales
</div>


    <div class="item" onclick="go('<%=request.getContextPath()%>/admin/view-greports.jsp')">
    📊 Reports
</div>


    <div class="item" onclick="go('<%=request.getContextPath()%>/admin/stock.jsp')">
        📥 Stock Management
    </div>

</nav>


    <!-- MAIN AREA -->
    <main class="content">

        <!-- CENTERED BIG STATS -->
        <div class="stats-box">
            <div class="stat">
                <div class="n">₹ <%= request.getAttribute("revenue") %></div>
                <div class="l">Revenue Today</div>
            </div>

            <div class="stat">
                <div class="n"><%= request.getAttribute("units") %></div>
                <div class="l">Units Sold (7 days)</div>
            </div>

            <div class="stat low">
                <div class="n"><%= request.getAttribute("lowStock") %></div>
                <div class="l">Low Stock Items</div>
            </div>
        </div>

        <footer>
            Smart Multi-Shop Inventory Management System — Grocery Admin
        </footer>

    </main>

</div>

</body>
</html>
