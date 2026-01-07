<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String username = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");
    String category = (String) session.getAttribute("category");

    if (username == null || role == null || !role.equals("admin") || category == null || !category.equals("grocery")) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String err = request.getParameter("err");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8"/>
<title>Add Grocery Staff</title>

<style>
    /* CRITICAL FIX: Ensures padding doesn't increase element width */
    * {
        box-sizing: border-box;
    }

    body {
        margin: 0;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        background: #eef1f6;
        font-family: "Segoe UI", Arial, sans-serif;
    }

    .card {
        width: 100%;
        max-width: 420px; /* Better for alignment on small screens */
        padding: 40px;
        border-radius: 20px;
        background: rgba(255,255,255,0.95);
        backdrop-filter: blur(12px);
        box-shadow: 0 18px 50px rgba(0,0,0,0.12);
        animation: fade .35s ease-out;
    }

    @keyframes fade {
        from {opacity:0; transform:translateY(15px);}
        to {opacity:1; transform:translateY(0);}
    }

    h2 {
        text-align: center;
        margin: 0 0 30px 0;
        color: #22a145;
        font-size: 26px;
        font-weight: 800;
    }

    label {
        font-size: 14px;
        font-weight: 600;
        color: #444;
        margin-bottom: 8px;
        display: block;
        margin-left: 2px; /* Slight alignment with input curve */
    }

    input {
        width: 100%;
        padding: 14px;
        border-radius: 10px;
        border: 1px solid #d0d7e2;
        font-size: 15px;
        margin-bottom: 20px;
        transition: 0.2s;
        background: #fbfcfe;
    }

    input:focus {
        border-color: #28a745;
        outline: none;
        box-shadow: 0 0 0 4px rgba(40,167,69,0.15);
    }

    .btn {
        width: 100%;
        padding: 15px;
        border: none;
        border-radius: 10px;
        font-size: 16px;
        font-weight: 700;
        cursor: pointer;
        transition: 0.2s;
    }

    .btn-primary {
        background: #2bbb4f;
        color: white;
        margin-bottom: 15px;
        box-shadow: 0 4px 12px rgba(43, 187, 79, 0.25);
    }
    
    .btn-primary:hover {
        background: #239b42;
        transform: translateY(-1px);
    }

    .btn-secondary {
        background: #f0f2f5;
        color: #555;
    }
    
    .btn-secondary:hover {
        background: #e4e7eb;
        color: #333;
    }

    .error {
        background: #fff5f5;
        border: 1px solid #fc8181;
        color: #c53030;
        padding: 12px;
        border-radius: 8px;
        margin-bottom: 25px;
        font-size: 14px;
        text-align: center;
    }
</style>
</head>

<body>

<div class="card">

    <h2>Create Grocery Staff</h2>

    <% if ("missing".equals(err)) { %>
        <div class="error">All fields are required.</div>
    <% } else if ("failed".equals(err)) { %>
        <div class="error">Failed to add staff. Username may already exist.</div>
    <% } %>

    <form action="<%=request.getContextPath()%>/StaffServlet" method="post">
        <input type="hidden" name="action" value="add" />

        <label>Username</label>
        <input type="text" name="username" placeholder="Enter staff username" required />

        <label>Password</label>
        <input type="password" name="password" placeholder="Create staff password" required />

        <button type="submit" class="btn btn-primary">Create Staff</button>

        <button type="button" class="btn btn-secondary"
            onclick="location.href='<%=request.getContextPath()%>/StaffServlet?action=list'">
            Cancel
        </button>
    </form>

</div>

</body>
</html>