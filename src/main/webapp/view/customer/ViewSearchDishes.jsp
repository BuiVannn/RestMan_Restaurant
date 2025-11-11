<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, buivan.pttk.model.Dish" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh Sách Món Ăn</title>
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
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            padding: 20px;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.15);
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 15px;
            padding-bottom: 15px;
            border-bottom: 2px solid #f0f0f0;
        }

        .back-link {
            display: inline-flex;
            align-items: center;
            gap: 5px;
            color: #1e88e5;
            text-decoration: none;
            font-weight: 600;
            font-size: 13px;
            transition: color 0.3s;
        }

        .back-link:hover {
            color: #1565c0;
        }

        h1 {
            color: #1565c0;
            font-size: 24px;
        }

        .search-bar {
            display: flex;
            gap: 8px;
            margin-bottom: 15px;
            background: #f8f9fa;
            padding: 12px;
            border-radius: 8px;
        }

        .search-bar input {
            flex: 1;
            padding: 8px 15px;
            border: 2px solid #e0e0e0;
            border-radius: 6px;
            font-size: 14px;
        }

        .search-bar input:focus {
            outline: none;
            border-color: #1e88e5;
            box-shadow: 0 0 0 3px rgba(30, 136, 229, 0.1);
        }

        .search-bar button {
            padding: 8px 20px;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s;
        }

        .search-bar button:hover {
            transform: translateY(-1px);
            box-shadow: 0 4px 10px rgba(30, 136, 229, 0.3);
        }

        .result-info {
            margin-bottom: 15px;
            padding: 10px 12px;
            background: #e3f2fd;
            border-left: 3px solid #1e88e5;
            border-radius: 5px;
            color: #1565c0;
            font-weight: 600;
            font-size: 13px;
        }

        .dish-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
            gap: 15px;
            margin-bottom: 20px;
        }

        .dish-card {
            background: white;
            border: 1px solid #e0e0e0;
            border-radius: 10px;
            overflow: hidden;
            transition: all 0.3s;
            cursor: pointer;
        }

        .dish-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 20px rgba(30, 136, 229, 0.2);
            border-color: #1e88e5;
        }

        .dish-image-wrapper {
            width: 100%;
            height: 140px;
            overflow: hidden;
            background: linear-gradient(135deg, #e3f2fd 0%, #bbdefb 100%);
            display: flex;
            align-items: center;
            justify-content: center;
            color: #1e88e5;
            font-size: 36px;
            position: relative;
        }

        /* ===== THÊM CSS CHO ẢNH THẬT ===== */
        .dish-image-wrapper img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            display: block;
        }

        .dish-info {
            padding: 12px;
        }

        .dish-name {
            font-size: 15px;
            font-weight: 600;
            color: #333;
            margin-bottom: 6px;
            min-height: 36px;
            line-height: 1.2;
            display: -webkit-box;
            -webkit-line-clamp: 2;
            -webkit-box-orient: vertical;
            overflow: hidden;
        }

        .dish-category {
            display: inline-block;
            padding: 3px 8px;
            background: #e3f2fd;
            color: #1565c0;
            font-size: 11px;
            border-radius: 12px;
            margin-bottom: 6px;
            font-weight: 600;
        }

        .dish-description {
            font-size: 12px;
            color: #777;
            margin-bottom: 10px;
            line-height: 1.4;
            max-height: 34px;
            overflow: hidden;
            display: -webkit-box;
            -webkit-line-clamp: 2;
            -webkit-box-orient: vertical;
        }

        .dish-footer {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding-top: 10px;
            border-top: 1px solid #f0f0f0;
        }

        .dish-price {
            font-size: 17px;
            color: #1e88e5;
            font-weight: 700;
        }

        .btn-detail {
            padding: 6px 14px;
            background: #1e88e5;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-size: 12px;
            font-weight: 600;
            transition: all 0.3s;
        }

        .btn-detail:hover {
            background: #1565c0;
        }

        /* Pagination - Compact */
        .pagination-section {
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 8px;
            margin-top: 20px;
            padding-top: 15px;
            border-top: 2px solid #f0f0f0;
        }

        .pagination {
            display: flex;
            gap: 4px;
            align-items: center;
        }

        .page-link {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            min-width: 32px;
            height: 32px;
            padding: 0 8px;
            background: white;
            color: #1e88e5;
            text-decoration: none;
            border: 1px solid #1e88e5;
            border-radius: 6px;
            font-size: 13px;
            font-weight: 600;
            transition: all 0.3s;
        }

        .page-link:hover:not(.disabled):not(.active) {
            background: #e3f2fd;
        }

        .page-link.active {
            background: #1e88e5;
            color: white;
        }

        .page-link.disabled {
            opacity: 0.4;
            cursor: not-allowed;
            pointer-events: none;
        }

        .page-info {
            font-size: 12px;
            color: #666;
            margin: 0 10px;
        }

        .no-results {
            text-align: center;
            padding: 40px 20px;
            color: #999;
        }

        .no-results-icon {
            font-size: 48px;
            margin-bottom: 15px;
        }

        .no-results p {
            font-size: 16px;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .container {
                padding: 15px;
            }

            h1 {
                font-size: 20px;
            }

            .dish-grid {
                grid-template-columns: repeat(auto-fill, minmax(160px, 1fr));
                gap: 12px;
            }

            .pagination {
                flex-wrap: wrap;
            }
        }
    </style>
</head>
<body>
    <%
        // Lấy dữ liệu từ request attributes
        @SuppressWarnings("unchecked")
        List<Dish> dishes = (List<Dish>) request.getAttribute("dishes");
        String searchKeyword = (String) request.getAttribute("searchKeyword");
        Integer resultCount = (Integer) request.getAttribute("resultCount");
        Integer currentPage = (Integer) request.getAttribute("currentPage");
        Integer totalPages = (Integer) request.getAttribute("totalPages");

        if (resultCount == null) resultCount = 0;
        if (currentPage == null) currentPage = 1;
        if (totalPages == null) totalPages = 1;

        // Build URL params
        String baseUrl = request.getContextPath() + "/dishes";
        String searchParam = (searchKeyword != null && !searchKeyword.trim().isEmpty())
                             ? "&dishName=" + java.net.URLEncoder.encode(searchKeyword, "UTF-8")
                             : "";
    %>

    <div class="container">
        <div class="header">
            <h1>🍽️ Danh Sách Món Ăn</h1>
            <a href="<%= request.getContextPath() %>/view/customer/ViewMainCustomer.jsp" class="back-link">
                ← Quay lại
            </a>
        </div>

        <!-- Search bar -->
        <form action="<%= request.getContextPath() %>/dishes" method="GET" class="search-bar">
            <input type="text"
                   name="dishName"
                   placeholder="🔍 Tìm món ăn..."
                   value="<%= searchKeyword != null ? searchKeyword : "" %>">
            <button type="submit">Tìm</button>
        </form>

        <!-- Result info -->
        <div class="result-info">
            <% if (searchKeyword != null && !searchKeyword.trim().isEmpty()) { %>
                ✓ Tìm thấy <strong><%= resultCount %></strong> món với từ khóa "<strong><%= searchKeyword %></strong>"
            <% } else { %>
                Tổng cộng: <strong><%= resultCount %></strong> món ăn
            <% } %>
        </div>

        <!-- Dish grid -->
        <% if (dishes != null && !dishes.isEmpty()) { %>
            <div class="dish-grid">
                <% for (Dish dish : dishes) { %>
                    <div class="dish-card" onclick="window.location.href='<%= request.getContextPath() %>/dishes?action=detail&dishId=<%= dish.getId() %>'">
                        <!-- ===== SỬA PHẦN NÀY - HIỂN THỊ ẢNH ===== -->
                        <div class="dish-image-wrapper">
                            <% if (dish.getImageUrl() != null && !dish.getImageUrl().isEmpty()) { %>
                                <img src="<%= request.getContextPath() %><%= dish.getImageUrl() %>"
                                     alt="<%= dish.getName() %>">
                            <% } else { %>
                                🍽️
                            <% } %>
                        </div>

                        <div class="dish-info">
                            <div class="dish-name"><%= dish.getName() %></div>
                            <span class="dish-category">📂 <%= dish.getCategory() %></span>
                            <p class="dish-description"><%= dish.getDescription() != null ? dish.getDescription() : "" %></p>

                            <div class="dish-footer">
                                <div class="dish-price">
                                    <%= String.format("%,d", (long)dish.getPrice()) %> ₫
                                </div>
                                <a href="<%= request.getContextPath() %>/dishes?action=detail&dishId=<%= dish.getId() %>"
                                   class="btn-detail" onclick="event.stopPropagation()">
                                    Chi tiết
                                </a>
                            </div>
                        </div>
                    </div>
                <% } %>
            </div>

            <!-- Pagination -->
            <% if (totalPages > 1) { %>
                <div class="pagination-section">
                    <div class="pagination">
                        <!-- Previous -->
                        <a href="<%= baseUrl %>?page=<%= currentPage - 1 %><%= searchParam %>"
                           class="page-link <%= currentPage == 1 ? "disabled" : "" %>">‹</a>

                        <!-- Pages -->
                        <% if (totalPages <= 7) { %>
                            <% for (int i = 1; i <= totalPages; i++) { %>
                                <a href="<%= baseUrl %>?page=<%= i %><%= searchParam %>"
                                   class="page-link <%= currentPage == i ? "active" : "" %>"><%= i %></a>
                            <% } %>
                        <% } else { %>
                            <a href="<%= baseUrl %>?page=1<%= searchParam %>"
                               class="page-link <%= currentPage == 1 ? "active" : "" %>">1</a>

                            <% if (currentPage > 4) { %>
                                <span class="page-link disabled">...</span>
                            <% } %>

                            <%
                                int start = Math.max(2, currentPage - 2);
                                int end = Math.min(totalPages - 1, currentPage + 2);
                                for (int i = start; i <= end; i++) {
                            %>
                                <a href="<%= baseUrl %>?page=<%= i %><%= searchParam %>"
                                   class="page-link <%= currentPage == i ? "active" : "" %>"><%= i %></a>
                            <% } %>

                            <% if (currentPage < totalPages - 3) { %>
                                <span class="page-link disabled">...</span>
                            <% } %>

                            <a href="<%= baseUrl %>?page=<%= totalPages %><%= searchParam %>"
                               class="page-link <%= currentPage == totalPages ? "active" : "" %>"><%= totalPages %></a>
                        <% } %>

                        <!-- Next -->
                        <a href="<%= baseUrl %>?page=<%= currentPage + 1 %><%= searchParam %>"
                           class="page-link <%= currentPage == totalPages ? "disabled" : "" %>">›</a>
                    </div>

                    <span class="page-info">
                        <%= currentPage %>/<%= totalPages %> (<%= resultCount %> món)
                    </span>
                </div>
            <% } %>
        <% } else { %>
            <div class="no-results">
                <div class="no-results-icon">🔍</div>
                <p>Không tìm thấy món ăn nào</p>
            </div>
        <% } %>
    </div>
</body>
</html>
