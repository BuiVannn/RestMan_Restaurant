<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ page import="buivan.pttk.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Quản Lý - RestMan Restaurant</title>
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
            padding: 20px;
        }

        .container {
            max-width: 1200px;
            margin: 0 auto;
        }

        /* Header Section */
        .header {
            background: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.15);
            margin-bottom: 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .header-left {
            display: flex;
            align-items: center;
            gap: 20px;
        }

        .logo {
            font-size: 48px;
            animation: bounce 2s infinite;
        }

        @keyframes bounce {
            0%, 100% { transform: translateY(0); }
            50% { transform: translateY(-10px); }
        }

        .header-text h1 {
            color: #1565c0;
            font-size: 32px;
            margin-bottom: 5px;
        }

        .header-text .subtitle {
            color: #666;
            font-size: 16px;
        }

        .user-info {
            display: flex;
            align-items: center;
            gap: 15px;
            padding: 15px 25px;
            background: #e3f2fd;
            border-radius: 50px;
        }

        .user-avatar {
            width: 50px;
            height: 50px;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            font-size: 24px;
            font-weight: 700;
        }

        .user-details {
            text-align: left;
        }

        .user-name {
            font-weight: 600;
            color: #333;
            font-size: 14px;
        }

        .user-role {
            font-size: 12px;
            color: #1565c0;
        }

        /* Menu Grid */
        .menu-section {
            background: white;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.15);
        }

        .section-title {
            font-size: 24px;
            color: #1565c0;
            margin-bottom: 30px;
            text-align: center;
            font-weight: 600;
        }

        .menu-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 25px;
        }

        .menu-card {
            background: white;
            border: 2px solid #e0e0e0;
            border-radius: 15px;
            padding: 35px 25px;
            text-align: center;
            transition: all 0.3s;
            cursor: pointer;
            position: relative;
            overflow: hidden;
        }

        .menu-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            height: 5px;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            transform: scaleX(0);
            transition: transform 0.3s;
        }

        .menu-card:hover::before {
            transform: scaleX(1);
        }

        .menu-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 40px rgba(30, 136, 229, 0.3);
            border-color: #1e88e5;
        }

        .menu-card .icon {
            font-size: 60px;
            margin-bottom: 20px;
            display: inline-block;
            animation: float 3s ease-in-out infinite;
        }

        @keyframes float {
            0%, 100% { transform: translateY(0); }
            50% { transform: translateY(-10px); }
        }

        .menu-card h3 {
            color: #333;
            font-size: 22px;
            margin-bottom: 10px;
            font-weight: 600;
        }

        .menu-card p {
            color: #666;
            font-size: 14px;
            line-height: 1.6;
        }

        .menu-card a {
            text-decoration: none;
            color: inherit;
            display: block;
        }

        /* Logout Button */
        .logout-section {
            text-align: center;
            margin-top: 30px;
        }

        .btn-logout {
            display: inline-flex;
            align-items: center;
            gap: 10px;
            padding: 12px 30px;
            background: white;
            color: #333;
            text-decoration: none;
            border-radius: 50px;
            font-weight: 600;
            transition: all 0.3s;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
        }

        .btn-logout:hover {
            background: #f44336;
            color: white;
            transform: translateY(-2px);
            box-shadow: 0 8px 20px rgba(244, 67, 54, 0.3);
        }

        /* Responsive */
        @media (max-width: 768px) {
            .header {
                flex-direction: column;
                gap: 20px;
            }

            .menu-grid {
                grid-template-columns: 1fr;
            }
        }

        /* Stats Cards (Optional - có thể thêm sau) */
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }

        .stat-card {
            background: white;
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            text-align: center;
        }

        .stat-number {
            font-size: 36px;
            font-weight: 700;
            color: #1e88e5;
            margin-bottom: 5px;
        }

        .stat-label {
            font-size: 14px;
            color: #999;
        }
    </style>
</head>
<body>
    <%
        User user = (User) session.getAttribute("user");
        String userName = "Quản lý";
        if (user != null) {
            userName = user.getFullName();
        }
    %>

    <div class="container">
        <!-- Header -->
        <div class="header">
            <div class="header-left">
                <div class="logo">🏪</div>
                <div class="header-text">
                    <h1>RestMan Restaurant</h1>
                    <p class="subtitle">Hệ thống quản lý nhà hàng</p>
                </div>
            </div>
            <div class="user-info">
                <div class="user-avatar">
                    <%= userName.substring(0, 1).toUpperCase() %>
                </div>
                <div class="user-details">
                    <div class="user-name"><%= userName %></div>
                    <div class="user-role">👨‍💼 Quản lý</div>
                </div>
            </div>
        </div>

        <!-- Optional: Stats Section - Có thể thêm sau -->
        <!--
        <div class="stats-grid">
            <div class="stat-card">
                <div class="stat-number">25</div>
                <div class="stat-label">Nhà cung cấp</div>
            </div>
            <div class="stat-card">
                <div class="stat-number">150</div>
                <div class="stat-label">Món ăn</div>
            </div>
            <div class="stat-card">
                <div class="stat-number">1,250</div>
                <div class="stat-label">Đơn hàng</div>
            </div>
            <div class="stat-card">
                <div class="stat-number">45</div>
                <div class="stat-label">Nhân viên</div>
            </div>
        </div>
        -->

        <!-- Menu Section -->
        <div class="menu-section">
            <h2 class="section-title">📊 Chức Năng Quản Lý</h2>

            <div class="menu-grid">
                <!-- Card 1: Thống kê NCC -->
                <div class="menu-card">
                    <a href="<%= request.getContextPath() %>/supplier/statistic">
                        <div class="icon">📈</div>
                        <h3>Thống Kê Nhà Cung Cấp</h3>
                        <p>Xem thống kê chi tiết số lượng hàng hóa nhập từ các nhà cung cấp theo thời gian</p>
                    </a>
                </div>


            </div>
        </div>

        <!-- Logout Button -->
        <div class="logout-section">
            <a href="<%= request.getContextPath() %>/logout" class="btn-logout">
                <span>🚪</span>
                <span>Đăng Xuất</span>
            </a>
        </div>
    </div>
</body>
</html>
