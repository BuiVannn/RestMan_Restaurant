<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Chủ - RestMan Restaurant</title>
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
            align-items: center;
            justify-content: center;
            padding: 20px;
        }

        .container {
            max-width: 500px;
            width: 100%;
            background: white;
            padding: 40px;
            border-radius: 20px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            text-align: center;
        }

        .logo {
            font-size: 48px;
            margin-bottom: 20px;
            animation: bounce 2s infinite;
        }

        @keyframes bounce {
            0%, 100% { transform: translateY(0); }
            50% { transform: translateY(-5px); }
        }

        h1 {
            color: #1565c0;
            margin-bottom: 10px;
            font-size: 32px;
        }

        .subtitle {
            color: #666;
            margin-bottom: 40px;
            font-size: 16px;
        }

        .user-info {
            background: #e3f2fd;
            padding: 15px;
            border-radius: 10px;
            margin-bottom: 30px;
            border-left: 4px solid #1e88e5;
        }

        .user-info p {
            color: #555;
            font-size: 14px;
            margin: 5px 0;
        }

        .user-info strong {
            color: #1565c0;
        }

        .search-section {
            margin-bottom: 30px;
        }

        .search-section h2 {
            color: #333;
            margin-bottom: 20px;
            font-size: 20px;
        }

        .search-form {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
        }

        .search-form input {
            flex: 1;
            padding: 12px 20px;
            border: 2px solid #e0e0e0;
            border-radius: 10px;
            font-size: 16px;
            transition: all 0.3s;
        }

        .search-form input:focus {
            outline: none;
            border-color: #1e88e5;
            box-shadow: 0 0 0 3px rgba(30, 136, 229, 0.1);
        }

        .btn {
            padding: 12px 30px;
            border: none;
            border-radius: 10px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s;
            text-decoration: none;
            display: inline-block;
        }

        .btn-primary {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
        }

        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 10px 20px rgba(30, 136, 229, 0.3);
        }

        .btn-secondary {
            background: white;
            color: #1e88e5;
            border: 2px solid #1e88e5;
        }

        .btn-secondary:hover {
            background: #1e88e5;
            color: white;
        }

        .quick-actions {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
            margin-top: 20px;
        }

        .action-card {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            padding: 20px;
            border-radius: 10px;
            text-decoration: none;
            transition: transform 0.3s, box-shadow 0.3s;
        }

        .action-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 10px 20px rgba(30, 136, 229, 0.3);
        }

        .action-card .icon {
            font-size: 32px;
            margin-bottom: 10px;
        }

        .action-card .label {
            font-size: 14px;
            font-weight: 600;
        }

        .logout-link {
            margin-top: 20px;
            color: #999;
            text-decoration: none;
            font-size: 14px;
            display: inline-flex;
            align-items: center;
            gap: 5px;
            transition: all 0.3s;
        }

        .logout-link:hover {
            color: #1e88e5;
        }

        /* Responsive */
        @media (max-width: 576px) {
            .container {
                padding: 30px 20px;
            }

            h1 {
                font-size: 26px;
            }

            .search-form {
                flex-direction: column;
            }

            .quick-actions {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="logo">🍽️</div>
        <h1>RestMan Restaurant</h1>
        <p class="subtitle">Chào mừng quý khách đến với nhà hàng của chúng tôi</p>

        <!-- Thông tin khách hàng -->
        <c:if test="${not empty sessionScope.customer}">
            <div class="user-info">
                <p><strong>👤 Khách hàng:</strong> ${sessionScope.customer.fullName}</p>
                <p><strong>📧 Email:</strong> ${sessionScope.customer.email}</p>
            </div>
        </c:if>

        <!-- Phần tìm kiếm món -->
        <div class="search-section">
            <h2>🔍 Tìm Kiếm Món Ăn</h2>
            <form action="<%= request.getContextPath() %>/dishes" method="GET" class="search-form">
                <input type="text"
                       name="dishName"
                       placeholder="Nhập tên món ăn..."
                       required>
                <button type="submit" class="btn btn-primary">Tìm</button>
            </form>

            <a href="<%= request.getContextPath() %>/dishes" class="btn btn-secondary">
                Xem tất cả món ăn
            </a>
        </div>

        <!-- Quick Actions (Optional - có thể thêm) -->
        <!--
        <div class="quick-actions">
            <a href="<%= request.getContextPath() %>/dishes" class="action-card">
                <div class="icon">📋</div>
                <div class="label">Thực Đơn</div>
            </a>
            <a href="<%= request.getContextPath() %>/bookings" class="action-card">
                <div class="icon">📅</div>
                <div class="label">Đặt Bàn</div>
            </a>
        </div>
        -->

        <!-- Logout link -->
        <a href="<%= request.getContextPath() %>/logout" class="logout-link">
            <span>🚪</span>
            <span>Đăng xuất</span>
        </a>
    </div>
</body>
</html>
