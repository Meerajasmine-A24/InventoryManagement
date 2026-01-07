<!DOCTYPE html>
<html>
<head>
    <title>Smart Inventory - Login</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: #f5f6fa;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .login-container {
            width: 380px;
            padding: 30px;
            background: white;
            border-radius: 14px;
            box-shadow: 0px 6px 25px rgba(0, 0, 0, 0.15);
        }

        .login-container h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #333;
            font-size: 24px;
            font-weight: bold;
        }

        input, select {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 7px;
            font-size: 15px;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #28a745;
            color: white;
            border: none;
            border-radius: 7px;
            font-size: 17px;
            cursor: pointer;
            margin-top: 10px;
            transition: 0.2s ease-in-out;
        }

        button:hover {
            background: #218838;
        }

        .footer-text {
            margin-top: 18px;
            text-align: center;
            font-size: 13px;
            color: #666;
        }
    </style>
</head>

<body>

    <div class="login-container">
        <h2>Login</h2>

        <!-- ERROR MESSAGE HERE -->
       <%
    String error = request.getParameter("error");
    if (error != null && error.equals("1")) {
%>
    <div style="color: red; text-align: center; margin-bottom: 10px;">
        Invalid username or password!
    </div>
<%
    }
%>


        <form action="LoginServlet" method="post">
            <input type="text" name="username" placeholder="Enter Username" required>
            <input type="password" name="password" placeholder="Enter Password" required>

            <select name="role" required>
                <option value="" disabled selected>Select Role</option>
                <option value="admin">Admin</option>
                <option value="staff">Staff</option>
            </select>

            <button type="submit">Login</button>
        </form>

        <div class="footer-text">
            Smart Inventory Management System
        </div>
    </div>

</body>
</html>
