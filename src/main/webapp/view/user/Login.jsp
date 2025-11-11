<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng Nhập - RestMan Restaurant</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .login-container {
            background: white;
            padding: 50px;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            max-width: 450px;
            width: 100%;
        }

        .back-link {
            display: inline-flex;
            align-items: center;
            gap: 5px;
            color: #1e88e5;
            text-decoration: none;
            margin-bottom: 20px;
            font-size: 14px;
            font-weight: 600;
            transition: all 0.3s;
        }

        .back-link:hover {
            color: #1565c0;
        }

        .logo {
            text-align: center;
            font-size: 60px;
            margin-bottom: 20px;
        }

        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 10px;
            font-size: 28px;
        }

        .role-badge {
            text-align: center;
            display: inline-block;
            width: 100%;
            margin-bottom: 30px;
        }

        .role-badge span {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            padding: 8px 20px;
            border-radius: 20px;
            font-size: 14px;
            font-weight: 600;
        }

        .form-group {
            margin-bottom: 25px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            color: #555;
            font-weight: 600;
            font-size: 14px;
        }

        .form-group input {
            width: 100%;
            padding: 15px;
            border: 2px solid #e0e0e0;
            border-radius: 10px;
            font-size: 16px;
            transition: border-color 0.3s;
        }

        .form-group input:focus {
            outline: none;
            border-color: #1e88e5;
            box-shadow: 0 0 0 3px rgba(30, 136, 229, 0.1);
        }

        .error-message {
            background: #ffebee;
            color: #c62828;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            font-size: 14px;
            border-left: 4px solid #c62828;
        }

        .success-message {
            background: #e8f5e9;
            color: #2e7d32;
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 20px;
            font-size: 14px;
            border-left: 4px solid #4caf50;
        }

        .btn-login {
            width: 100%;
            padding: 15px;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            border: none;
            border-radius: 10px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.3s, box-shadow 0.3s;
        }

        .btn-login:hover {
            transform: translateY(-2px);
            box-shadow: 0 10px 25px rgba(30, 136, 229, 0.3);
        }

        .btn-login:active {
            transform: translateY(0);
        }

        .footer-links {
            text-align: center;
            margin-top: 25px;
            font-size: 14px;
            color: #999;
        }

        .footer-links a {
            color: #1e88e5;
            text-decoration: none;
            font-weight: 600;
            transition: all 0.3s;
        }

        .footer-links a:hover {
            color: #1565c0;
            text-decoration: underline;
        }

        /* Responsive */
        @media (max-width: 576px) {
            .login-container {
                padding: 30px 20px;
            }

            h1 {
                font-size: 24px;
            }

            .logo {
                font-size: 50px;
            }
        }
    </style>
</head>
<body>
    <div class="login-container">
        <a href="<%= request.getContextPath() %>/index.jsp" class="back-link">
            ← Quay lại
        </a>

        <div class="logo">🍽️</div>
        <h1>Đăng Nhập</h1>

        <div class="role-badge">
            <%
                String role = request.getParameter("role");
                if ("manager".equals(role)) {
            %>
                <span>👨‍💼 Quản Lý</span>
            <%
                } else {
            %>
                <span>👤 Khách Hàng</span>
            <%
                }
            %>
        </div>

        <!-- Hiển thị thông báo thành công đăng ký -->
        <% if ("registered".equals(request.getParameter("success"))) { %>
            <div class="success-message">
                ✅ Đăng ký thành công! Vui lòng đăng nhập.
            </div>
        <% } %>

        <!-- Hiển thị lỗi nếu có -->
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="error-message">
                ⚠️ <%= request.getAttribute("errorMessage") %>
            </div>
        <% } %>

        <!-- Form đăng nhập -->
        <form action="<%= request.getContextPath() %>/login" method="POST">
            <input type="hidden" name="role" value="<%= role != null ? role : "customer" %>">

            <div class="form-group">
                <label for="username">Tên đăng nhập</label>
                <input type="text"
                       id="username"
                       name="username"
                       placeholder="Nhập tên đăng nhập..."
                       required
                       autofocus>
            </div>

            <div class="form-group">
                <label for="password">Mật khẩu</label>
                <input type="password"
                       id="password"
                       name="password"
                       placeholder="Nhập mật khẩu..."
                       required>
            </div>

            <button type="submit" class="btn-login">
                Đăng Nhập
            </button>
        </form>

        <div class="footer-links">
            <% if (!"manager".equals(role)) { %>
                Chưa có tài khoản? <a href="<%= request.getContextPath() %>/view/user/Register.jsp">Đăng ký ngay</a>
            <% } %>
        </div>
    </div>
</body>
</html>
