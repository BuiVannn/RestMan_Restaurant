<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="buivan.pttk.model.Dish" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <%
        Dish dish = (Dish) request.getAttribute("dish");
        if (dish == null) {
            response.sendRedirect(request.getContextPath() + "/dishes");
            return;
        }
    %>
    <title><%= dish.getName() %> - Chi Tiết Món Ăn</title>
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
            padding: 15px;
            overflow-x: hidden;
        }

        .container {
            max-width: 900px;
            margin: 0 auto;
            background: white;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.15);
            overflow: hidden;
        }

        .header {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            padding: 20px 25px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .header h1 {
            font-size: 20px;
        }

        .back-link {
            color: white;
            text-decoration: none;
            display: flex;
            align-items: center;
            gap: 5px;
            padding: 8px 15px;
            background: rgba(255,255,255,0.2);
            border-radius: 6px;
            transition: background 0.3s;
            font-size: 13px;
            font-weight: 600;
        }

        .back-link:hover {
            background: rgba(255,255,255,0.3);
        }

        .dish-detail {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 25px;
            padding: 25px;
        }

        .dish-image-section {
            position: relative;
        }

        .dish-image {
            width: 100%;
            border-radius: 12px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
        }

        .no-image {
            width: 100%;
            height: 320px;
            background: linear-gradient(135deg, #e3f2fd 0%, #bbdefb 100%);
            border-radius: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 80px;
            color: #1e88e5;
        }

        .dish-category-badge {
            position: absolute;
            top: 12px;
            right: 12px;
            background: white;
            padding: 6px 12px;
            border-radius: 15px;
            font-weight: 600;
            font-size: 12px;
            color: #1565c0;
            box-shadow: 0 4px 10px rgba(0,0,0,0.15);
        }

        .dish-info-section {
            display: flex;
            flex-direction: column;
            justify-content: center;
        }

        .dish-name {
            font-size: 26px;
            color: #1565c0;
            margin-bottom: 15px;
            font-weight: 700;
            line-height: 1.2;
        }

        .dish-price {
            font-size: 32px;
            color: #1e88e5;
            font-weight: 700;
            margin-bottom: 20px;
        }

        .info-grid {
            display: grid;
            gap: 12px;
            margin-bottom: 20px;
        }

        .info-item {
            padding: 12px;
            background: #f8f9fa;
            border-radius: 8px;
            border-left: 3px solid #1e88e5;
        }

        .info-label {
            font-size: 11px;
            color: #888;
            text-transform: uppercase;
            letter-spacing: 0.5px;
            margin-bottom: 4px;
        }

        .info-value {
            font-size: 14px;
            color: #333;
            font-weight: 600;
        }

        .description-section {
            margin-top: 15px;
            padding: 15px;
            background: #fff9f0;
            border-left: 3px solid #ff9800;
            border-radius: 8px;
        }

        .description-section h3 {
            color: #333;
            margin-bottom: 8px;
            font-size: 15px;
        }

        .description-section p {
            color: #666;
            line-height: 1.6;
            font-size: 13px;
        }

        .action-buttons {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }

        .btn {
            flex: 1;
            padding: 10px 20px;
            border: none;
            border-radius: 8px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s;
            text-align: center;
            text-decoration: none;
            display: inline-block;
        }

        .btn-primary {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
        }

        .btn-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 20px rgba(30, 136, 229, 0.3);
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

        @media (max-width: 768px) {
            .container {
                border-radius: 0;
            }

            .dish-detail {
                grid-template-columns: 1fr;
                gap: 20px;
                padding: 20px;
            }

            .dish-name {
                font-size: 22px;
            }

            .dish-price {
                font-size: 28px;
            }

            .no-image {
                height: 250px;
                font-size: 60px;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🍽️ Chi Tiết Món Ăn</h1>
            <a href="javascript:history.back()" class="back-link">
                ← Quay lại
            </a>
        </div>

        <div class="dish-detail">
            <!-- Image section -->
            <div class="dish-image-section">
                <% if (dish.getImageUrl() != null && !dish.getImageUrl().isEmpty()) { %>
                    <img src="<%= request.getContextPath() %><%= dish.getImageUrl() %>"
                         alt="<%= dish.getName() %>" class="dish-image">
                <% } else { %>
                    <div class="no-image">🍽️</div>
                <% } %>
                <div class="dish-category-badge">📂 <%= dish.getCategory() %></div>
            </div>

            <!-- Info section -->
            <div class="dish-info-section">
                <div class="dish-name"><%= dish.getName() %></div>

                <div class="dish-price">
                    <%= String.format("%,d", (long)dish.getPrice()) %> ₫
                </div>

                <div class="info-grid">
                    <div class="info-item">
                        <div class="info-label">Phân loại</div>
                        <div class="info-value">📂 <%= dish.getCategory() %></div>
                    </div>

                    <div class="info-item">
                        <div class="info-label">Kích cỡ</div>
                        <div class="info-value">
                            📏
                            <%
                                String size = dish.getSize();
                                if ("small".equals(size)) {
                                    out.print("Nhỏ (Small)");
                                } else if ("medium".equals(size)) {
                                    out.print("Vừa (Medium)");
                                } else if ("large".equals(size)) {
                                    out.print("Lớn (Large)");
                                } else {
                                    out.print(size != null ? size : "Standard");
                                }
                            %>
                        </div>
                    </div>
                </div>

                <% if (dish.getDescription() != null && !dish.getDescription().isEmpty()) { %>
                    <div class="description-section">
                        <h3>Mô tả món ăn</h3>
                        <p><%= dish.getDescription() %></p>
                    </div>
                <% } %>

                <div class="action-buttons">
                    <a href="#" onclick="alert('Chức năng đặt món đang phát triển!'); return false;"
                       class="btn btn-primary">
                        🛒 Đặt món
                    </a>
                    <a href="<%= request.getContextPath() %>/dishes"
                       class="btn btn-secondary">
                        🔍 Xem món khác
                    </a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
