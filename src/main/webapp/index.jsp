<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>RestMan Restaurant - Hệ Thống Quản Lý Nhà Hàng</title>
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

        .welcome-container {
            background: white;
            padding: 60px;
            border-radius: 25px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            text-align: center;
            max-width: 700px;
            animation: fadeIn 0.8s ease-out;
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .logo {
            font-size: 80px;
            margin-bottom: 20px;
            animation: bounce 2s infinite;
        }

        @keyframes bounce {
            0%, 100% { transform: translateY(0); }
            50% { transform: translateY(-10px); }
        }

        h1 {
            color: #1565c0;
            margin-bottom: 15px;
            font-size: 42px;
            font-weight: 700;
        }

        .subtitle {
            color: #666;
            margin-bottom: 50px;
            font-size: 18px;
            line-height: 1.6;
        }

        .role-cards {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 25px;
            margin-bottom: 30px;
        }

        .role-card {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 40px 30px;
            border-radius: 15px;
            text-decoration: none;
            color: white;
            transition: all 0.3s;
            cursor: pointer;
            position: relative;
            overflow: hidden;
        }

        .role-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: -100%;
            width: 100%;
            height: 100%;
            background: rgba(255, 255, 255, 0.1);
            transition: left 0.5s;
        }

        .role-card:hover::before {
            left: 100%;
        }

        .role-card:last-child {
            background: linear-gradient(135deg, #ff9800 0%, #f57c00 100%);
        }

        .role-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 40px rgba(0,0,0,0.2);
        }

        .role-icon {
            font-size: 48px;
            margin-bottom: 15px;
        }

        .role-title {
            font-size: 22px;
            font-weight: 700;
            margin-bottom: 10px;
        }

        .role-desc {
            font-size: 14px;
            opacity: 0.9;
            line-height: 1.5;
        }

        .footer-text {
            color: #999;
            font-size: 14px;
            margin-top: 30px;
        }

        /* Responsive */
        @media (max-width: 600px) {
            .welcome-container {
                padding: 40px 30px;
            }

            h1 {
                font-size: 32px;
            }

            .subtitle {
                font-size: 16px;
            }

            .role-cards {
                grid-template-columns: 1fr;
            }

            .logo {
                font-size: 60px;
            }
        }
    </style>
</head>
<body>
    <div class="welcome-container">
        <div class="logo">🍽️</div>
        <h1>RestMan Restaurant</h1>
        <p class="subtitle">
            Hệ thống quản lý nhà hàng hiện đại<br>
            Vui lòng chọn vai trò để tiếp tục
        </p>

        <div class="role-cards">
            <!-- Card cho khách hàng -->
            <a href="<%= request.getContextPath() %>/view/user/Login.jsp?role=customer" class="role-card">
                <div class="role-icon">👤</div>
                <div class="role-title">Khách Hàng</div>
                <div class="role-desc">
                    Tìm kiếm món ăn, đặt bàn và xem thông tin món ăn
                </div>
            </a>

            <!-- Card cho quản lý -->
            <a href="<%= request.getContextPath() %>/view/user/Login.jsp?role=manager" class="role-card">
                <div class="role-icon">👨‍💼</div>
                <div class="role-title">Quản Lý</div>
                <div class="role-desc">
                    Xem thống kê, quản lý nhà cung cấp và kho hàng
                </div>
            </a>
        </div>

        <p class="footer-text">
            © 2025 RestMan Restaurant. All rights reserved.
        </p>
    </div>
</body>
</html>
