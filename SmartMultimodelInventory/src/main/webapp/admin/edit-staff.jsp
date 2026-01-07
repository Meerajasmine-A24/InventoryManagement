<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.inventory.model.Staff" %>
<%
    String usernameSession = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");
    String category = (String) session.getAttribute("category");
    if (usernameSession == null || role == null || !role.equals("admin") || category == null || !category.equals("grocery")) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    Staff staff = (Staff) request.getAttribute("staff");
    if (staff == null) {
        response.sendRedirect(request.getContextPath() + "/StaffServlet?action=list&err=notfound");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8"/>
<title>Edit Staff</title>
<style>
    /* Global Reset for Alignment */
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
        font-family: "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
    }

    .card {
        width: 100%;
        max-width: 420px;
        padding: 40px;
        border-radius: 20px;
        background: rgba(255, 255, 255, 0.95);
        backdrop-filter: blur(10px);
        box-shadow: 0 18px 50px rgba(0, 0, 0, 0.1);
    }

    h2 {
        text-align: center;
        margin: 0 0 30px 0;
        color: #22a145; /* Grocery Green */
        font-size: 26px;
        font-weight: 800;
    }

    label {
        font-size: 14px;
        font-weight: 600;
        color: #444;
        margin-bottom: 8px;
        display: block;
    }

    .sub-label {
        font-weight: 400;
        font-size: 12px;
        color: #888;
    }

    input[type="text"], 
    input[type="password"] {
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
        margin-bottom: 12px;
    }

    .btn-primary {
        background: #2bbb4f;
        color: white;
        box-shadow: 0 4px 12px rgba(43, 187, 79, 0.25);
    }

    .btn-primary:hover {
        background: #239b42;
        transform: translateY(-1px);
    }

    .btn-secondary {
        background: #e3e6eb;
        color: #333;
        margin-bottom: 0;
    }

    .btn-secondary:hover {
        background: #d2d5da;
        color: #000;
    }
</style>
</head>
<body>

<div class="card">
    <h2>Edit Staff</h2>

    <form action="<%=request.getContextPath()%>/StaffServlet" method="post">
        <input type="hidden" name="action" value="update" />
        <input type="hidden" name="id" value="<%=staff.getId()%>" />

        <label>Username</label>
        <input type="text" name="username" value="<%=staff.getUsername()%>" required />

        <label>
            Password 
            <span class="sub-label"></span>
        </label>
        <input type="password" name="password" placeholder="New password" />

        <button type="submit" class="btn btn-primary">Save Changes</button>
        
        <button type="button" class="btn btn-secondary" 
            onclick="location.href='<%=request.getContextPath()%>/StaffServlet?action=list'">
            Cancel
        </button>
    </form>
</div>

</body>
</html>