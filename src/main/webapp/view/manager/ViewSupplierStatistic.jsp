<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thống Kê NCC - RestMan</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            height: 100vh;
            overflow: hidden;
            padding: 15px;
        }

        .container {
            height: calc(100vh - 30px);
            background: white;
            border-radius: 12px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.15);
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        /* Header - Fixed */
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 25px;
            border-bottom: 2px solid #f0f0f0;
            flex-shrink: 0;
        }

        .header-left h1 {
            color: #333;
            font-size: 24px;
            margin-bottom: 3px;
        }

        .header-left .subtitle {
            color: #999;
            font-size: 12px;
        }

        .back-link {
            display: inline-flex;
            align-items: center;
            gap: 6px;
            padding: 8px 15px;
            background: #f8f9fa;
            color: #1e88e5;
            text-decoration: none;
            border-radius: 6px;
            font-weight: 600;
            font-size: 13px;
            transition: all 0.3s;
        }

        .back-link:hover {
            background: #1e88e5;
            color: white;
        }

        /* Filter Form - Fixed */
        .filter-section {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 15px 25px;
            flex-shrink: 0;
        }

        .filter-form {
            display: flex;
            align-items: center;
            gap: 15px;
            flex-wrap: wrap;
        }

        .form-group {
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .filter-label {
            color: white;
            font-weight: 600;
            font-size: 13px;
            white-space: nowrap;
        }

        .filter-form input {
            padding: 8px 12px;
            border: none;
            border-radius: 6px;
            font-size: 13px;
            width: 150px;
        }

        .filter-form input:focus {
            outline: 3px solid rgba(255,255,255,0.5);
        }

        .btn-submit {
            background: white;
            color: #1e88e5;
            padding: 8px 25px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 13px;
            font-weight: 700;
            transition: all 0.3s;
            white-space: nowrap;
            margin-left: auto;
        }

        .btn-submit:hover {
            background: #f8f9fa;
            transform: translateY(-1px);
            box-shadow: 0 3px 10px rgba(0,0,0,0.2);
        }

        /* Messages - Compact */
        .message-section {
            padding: 0 25px;
            flex-shrink: 0;
        }

        .error-message {
            background: #ffebee;
            color: #c62828;
            padding: 10px 15px;
            border-radius: 6px;
            margin: 10px 0;
            font-size: 13px;
            font-weight: 600;
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .date-display {
            background: #e3f2fd;
            padding: 8px 15px;
            border-radius: 6px;
            margin: 10px 0;
            text-align: center;
            color: #1565c0;
            font-weight: 600;
            font-size: 13px;
        }

        /* Stats - Compact */
        .stats-summary {
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 10px;
            padding: 10px 25px;
            flex-shrink: 0;
        }

        .stat-card {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 12px;
            border-radius: 8px;
            color: white;
            text-align: center;
        }

        .stat-number {
            font-size: 24px;
            font-weight: 700;
            margin-bottom: 4px;
        }

        .stat-label {
            font-size: 11px;
            opacity: 0.9;
        }

        /* Table Section - NO SCROLL */
        .table-container {
            flex: 1;
            overflow: hidden;
            padding: 0 25px 0 25px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            font-size: 13px;
        }

        table thead {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
        }

        table th {
            padding: 10px;
            text-align: left;
            color: white;
            font-weight: 600;
            font-size: 12px;
            text-transform: uppercase;
        }

        table td {
            padding: 10px;
            border-bottom: 1px solid #f0f0f0;
            color: #333;
        }

        table tbody tr:hover {
            background: #e3f2fd;
        }

        .td-number {
            text-align: right;
            font-weight: 600;
        }

        .td-currency {
            text-align: right;
            font-weight: 600;
            color: #4caf50;
        }

        .td-avg {
            text-align: right;
            font-weight: 600;
            color: #ff9800;
        }

        .btn-detail {
            display: inline-flex;
            align-items: center;
            gap: 4px;
            padding: 6px 12px;
            background: #ff9800;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-size: 12px;
            font-weight: 600;
            transition: all 0.3s;
        }

        .btn-detail:hover {
            background: #f57c00;
            transform: translateX(2px);
        }

        /* Pagination - AT BOTTOM */
        .pagination-section {
            padding: 15px 25px;
            display: flex;
            justify-content: center;
            align-items: center;
            gap: 10px;
            flex-shrink: 0;
            border-top: 2px solid #f0f0f0;
            background: #f8f9fa;
        }

        .pagination {
            display: flex;
            gap: 5px;
            align-items: center;
        }

        .page-link {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            min-width: 35px;
            height: 35px;
            padding: 0 10px;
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
            font-size: 13px;
            color: #666;
            margin: 0 10px;
        }

        /* No Data */
        .no-data {
            text-align: center;
            padding: 40px 20px;
            color: #999;
        }

        .no-data-icon {
            font-size: 50px;
            margin-bottom: 15px;
            opacity: 0.5;
        }

        .no-data-text {
            font-size: 15px;
            color: #666;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .filter-form {
                flex-direction: column;
                align-items: stretch;
            }

            .form-group {
                flex-direction: column;
                align-items: stretch;
            }

            .filter-form input {
                width: 100%;
            }

            .btn-submit {
                margin-left: 0;
            }

            .stats-summary {
                grid-template-columns: repeat(2, 1fr);
            }

            .pagination {
                flex-wrap: wrap;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <!-- Header -->
        <div class="header">
            <div class="header-left">
                <h1>📈 Thống Kê Nhà Cung Cấp</h1>
                <p class="subtitle">Theo dõi số lượng hàng nhập từ các nhà cung cấp</p>
            </div>
            <a href="${pageContext.request.contextPath}/view/manager/ViewMainManager.jsp" class="back-link">
                <span>←</span>
                <span>Quay lại</span>
            </a>
        </div>

        <!-- Filter Section -->
        <div class="filter-section">
            <form action="${pageContext.request.contextPath}/supplier/statistic" method="get" class="filter-form">
                <div class="form-group">
                    <label class="filter-label">Từ ngày:</label>
                    <input type="date" name="startDate" value="${startDate}" required>
                </div>

                <div class="form-group">
                    <label class="filter-label">Đến ngày:</label>
                    <input type="date" name="endDate" value="${endDate}" required>
                </div>

                <button type="submit" class="btn-submit">📊 Xem Thống Kê</button>
            </form>
        </div>

        <!-- Messages -->
        <div class="message-section">
            <c:if test="${not empty errorMessage}">
                <div class="error-message">
                    <span>⚠️</span>
                    <span>${errorMessage}</span>
                </div>
            </c:if>

            <c:if test="${not empty startDateDisplay}">
                <div class="date-display">
                    📅 Thống kê từ <strong>${startDateDisplay}</strong> đến <strong>${endDateDisplay}</strong>
                </div>
            </c:if>
        </div>

        <!-- Stats Summary (dùng allStatistics) -->
        <c:if test="${not empty allStatistics}">
            <div class="stats-summary">
                <div class="stat-card">
                    <div class="stat-number">${totalRecords}</div>
                    <div class="stat-label">Số lượng Nhà cung cấp</div>
                </div>
                <div class="stat-card">
                    <div class="stat-number">
                        <c:set var="totalReceipts" value="0" />
                        <c:forEach items="${allStatistics}" var="stat">
                            <c:set var="totalReceipts" value="${totalReceipts + stat.totalReceipts}" />
                        </c:forEach>
                        ${totalReceipts}
                    </div>
                    <div class="stat-label">Tổng phiếu nhập</div>
                </div>
                <div class="stat-card">
                    <div class="stat-number">
                        <c:set var="totalAmount" value="0" />
                        <c:forEach items="${allStatistics}" var="stat">
                            <c:set var="totalAmount" value="${totalAmount + stat.totalAmount}" />
                        </c:forEach>
                        <fmt:formatNumber value="${totalAmount / 1000000}" pattern="#,###.#" />M
                    </div>
                    <div class="stat-label">Tổng giá trị (VNĐ)</div>
                </div>
                <div class="stat-card">
                    <div class="stat-number">
                        <fmt:formatNumber value="${totalAmount / totalReceipts / 1000000}" pattern="#,###.#" />M
                    </div>
                    <div class="stat-label">GTTB mỗi phiếu</div>
                </div>
            </div>
        </c:if>

        <!-- Table Container (NO SCROLL) -->
        <div class="table-container">
            <c:choose>
                <c:when test="${not empty statistics}">
                    <table>
                        <thead>
                            <tr>
                                <th style="width: 50px;">STT</th>
                                <th>Nhà Cung Cấp</th>
                                <th style="width: 100px; text-align: center;">Số Lần Nhập</th>
                                <th style="width: 140px; text-align: center;" title="Giá trị trung bình mỗi lần nhập">GTTB/Phiếu</th>
                                <th style="width: 140px; text-align: center;">Tổng Giá Trị</th>
                                <th style="width: 120px; text-align: center;">Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${statistics}" var="stat" varStatus="status">
                                <tr>
                                    <td>${(currentPage - 1) * pageSize + status.count}</td>
                                    <td><strong>${stat.supplierName}</strong></td>
                                    <td class="td-number">${stat.totalReceipts}</td>
                                    <td class="td-avg">
                                        <fmt:formatNumber value="${stat.totalAmount / stat.totalReceipts}" pattern="#,###" /> ₫
                                    </td>
                                    <td class="td-currency">
                                        <fmt:formatNumber value="${stat.totalAmount}" pattern="#,###" /> ₫
                                    </td>
                                    <td style="text-align: center;">
                                        <a href="${pageContext.request.contextPath}/supplier/detail?supplierId=${stat.supplierId}&startDate=${startDate}&endDate=${endDate}"
                                           class="btn-detail">
                                            <span>Chi tiết</span>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <div class="no-data">
                        <div class="no-data-icon">📭</div>
                        <div class="no-data-text">Không có dữ liệu thống kê trong khoảng thời gian này</div>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- Pagination - AT BOTTOM -->
        <c:if test="${not empty statistics && totalPages > 1}">
            <div class="pagination-section">
                <div class="pagination">
                    <!-- Previous Button -->
                    <a href="?startDate=${startDate}&endDate=${endDate}&page=${currentPage - 1}"
                       class="page-link ${currentPage == 1 ? 'disabled' : ''}">
                        ‹
                    </a>

                    <!-- Page Numbers -->
                    <c:choose>
                        <c:when test="${totalPages <= 7}">
                            <!-- Show all pages if <= 7 -->
                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <a href="?startDate=${startDate}&endDate=${endDate}&page=${i}"
                                   class="page-link ${currentPage == i ? 'active' : ''}">
                                    ${i}
                                </a>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <!-- Smart pagination -->
                            <a href="?startDate=${startDate}&endDate=${endDate}&page=1"
                               class="page-link ${currentPage == 1 ? 'active' : ''}">1</a>

                            <c:if test="${currentPage > 4}">
                                <span class="page-link disabled">...</span>
                            </c:if>

                            <c:forEach begin="${currentPage - 2 > 1 ? currentPage - 2 : 2}"
                                       end="${currentPage + 2 < totalPages ? currentPage + 2 : totalPages - 1}"
                                       var="i">
                                <a href="?startDate=${startDate}&endDate=${endDate}&page=${i}"
                                   class="page-link ${currentPage == i ? 'active' : ''}">
                                    ${i}
                                </a>
                            </c:forEach>

                            <c:if test="${currentPage < totalPages - 3}">
                                <span class="page-link disabled">...</span>
                            </c:if>

                            <a href="?startDate=${startDate}&endDate=${endDate}&page=${totalPages}"
                               class="page-link ${currentPage == totalPages ? 'active' : ''}">
                                ${totalPages}
                            </a>
                        </c:otherwise>
                    </c:choose>

                    <!-- Next Button -->
                    <a href="?startDate=${startDate}&endDate=${endDate}&page=${currentPage + 1}"
                       class="page-link ${currentPage == totalPages ? 'disabled' : ''}">
                        ›
                    </a>
                </div>

                <span class="page-info">
                    Trang ${currentPage}/${totalPages} (${totalRecords} NCC)
                </span>
            </div>
        </c:if>
    </div>
</body>
</html>
