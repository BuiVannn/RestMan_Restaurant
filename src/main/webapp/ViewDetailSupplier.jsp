<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi Tiết NCC - RestMan</title>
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

        /* Header */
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

        /* Date Filter Display */
        .date-filter-section {
            padding: 0 25px;
            flex-shrink: 0;
        }

        .date-filter {
            background: #e3f2fd;
            padding: 8px 15px;
            border-radius: 6px;
            margin: 10px 0;
            text-align: center;
            color: #1565c0;
            font-weight: 600;
            font-size: 13px;
        }

        /* Supplier Info Card */
        .supplier-section {
            padding: 0 25px 15px 25px;
            flex-shrink: 0;
        }

        .supplier-card {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 20px;
            border-radius: 10px;
            color: white;
        }

        .supplier-card h2 {
            font-size: 20px;
            margin-bottom: 15px;
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .info-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 12px;
            font-size: 13px;
        }

        .info-item {
            display: flex;
            gap: 8px;
        }

        .info-label {
            font-weight: 600;
            opacity: 0.9;
        }

        /* Stats Summary */
        .stats-section {
            padding: 0 25px 10px 25px;
            flex-shrink: 0;
        }

        .stats-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 10px;
        }

        .stat-box {
            background: #f8f9fa;
            padding: 12px;
            border-radius: 8px;
            text-align: center;
            border: 2px solid #e0e0e0;
        }

        .stat-number {
            font-size: 24px;
            font-weight: 700;
            color: #1e88e5;
            margin-bottom: 4px;
        }

        .stat-label {
            font-size: 11px;
            color: #666;
            font-weight: 600;
        }

        /* Section Title */
        .section-title {
            padding: 15px 25px 10px 25px;
            flex-shrink: 0;
        }

        .section-title h3 {
            color: #333;
            font-size: 16px;
            padding-bottom: 8px;
            border-bottom: 2px solid #1e88e5;
        }

        /* Table Container - NO SCROLL nếu có pagination */
        .table-container {
            flex: 1;
            overflow-y: auto;
            padding: 0 25px 15px 25px;
        }

        /* Nếu có pagination thì remove scroll */
        .has-pagination .table-container {
            overflow: hidden;
            padding: 0 25px 0 25px;
        }

        table {
            width: 100%;
            border-collapse: separate;
            border-spacing: 0;
            font-size: 13px;
            border: 1px solid #e0e0e0;
            border-radius: 8px;
            overflow: hidden;
        }

        table thead {
            position: sticky;
            top: 0;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            z-index: 10;
        }

        .has-pagination table thead {
            position: static;
        }

        table th {
            padding: 12px;
            color: white;
            font-weight: 600;
            font-size: 12px;
            text-transform: uppercase;
            border-right: 1px solid rgba(255,255,255,0.2);
            border-bottom: 2px solid rgba(255,255,255,0.3);
        }

        table th:last-child {
            border-right: none;
        }

        /* Căn chỉnh header */
        table th:nth-child(1),
        table th:nth-child(2),
        table th:nth-child(3),
        table th:nth-child(4) {
            text-align: left;
        }

        table th:nth-child(5),
        table th:nth-child(6) {
            text-align: right;
        }

        table th:nth-child(7) {
            text-align: center;
        }

        table td {
            padding: 12px;
            border-bottom: 1px solid #f0f0f0;
            border-right: 1px solid #f0f0f0;
            color: #333;
        }

        table td:last-child {
            border-right: none;
        }

        table tbody tr:last-child td {
            border-bottom: none;
        }

        table tbody tr:hover {
            background: #e3f2fd;
        }

        .td-code {
            font-weight: 600;
            color: #1e88e5;
            text-align: left;
        }

        .td-number {
            text-align: right;
            font-weight: 600;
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

        /* Scrollbar */
        .table-container::-webkit-scrollbar {
            width: 8px;
        }

        .table-container::-webkit-scrollbar-track {
            background: #f1f1f1;
            border-radius: 10px;
        }

        .table-container::-webkit-scrollbar-thumb {
            background: #1e88e5;
            border-radius: 10px;
        }

        .table-container::-webkit-scrollbar-thumb:hover {
            background: #1565c0;
        }
    </style>
</head>
<body>
    <div class="container ${totalPages > 1 ? 'has-pagination' : ''}">
        <!-- Header -->
        <div class="header">
            <div class="header-left">
                <h1>📦 Chi Tiết Nhà Cung Cấp</h1>
                <p class="subtitle">Thông tin và lịch sử nhập hàng</p>
            </div>
            <a href="javascript:history.back()" class="back-link">
                <span>←</span>
                <span>Quay lại</span>
            </a>
        </div>

        <!-- Date Filter Display -->
        <c:if test="${not empty startDateDisplay}">
            <div class="date-filter-section">
                <div class="date-filter">
                    📅 Các phiếu nhập của nhà cung cấp từ <strong>${startDateDisplay}</strong> đến <strong>${endDateDisplay}</strong>
                </div>
            </div>
        </c:if>

        <!-- Supplier Info -->
        <div class="supplier-section">
            <div class="supplier-card">
                <h2>
                    <span>🏢</span>
                    <span>${supplier.name}</span>
                </h2>
                <div class="info-grid">
                    <div class="info-item">
                        <span class="info-label">📞 Điện thoại:</span>
                        <span>${supplier.phone}</span>
                    </div>
                    <div class="info-item">
                        <span class="info-label">🆔 Mã NCC:</span>
                        <span>#${supplier.id}</span>
                    </div>
                    <div class="info-item">
                        <span class="info-label">📧 Email:</span>
                        <span>${not empty supplier.email ? supplier.email : 'Chưa có'}</span>
                    </div>
                    <div class="info-item">
                        <span class="info-label">📍 Địa chỉ:</span>
                        <span>${not empty supplier.address ? supplier.address : 'Chưa có'}</span>
                    </div>
                </div>
            </div>
        </div>

        <!-- Stats Summary - GIỮ NGUYÊN LOGIC -->
        <c:if test="${not empty entries}">
            <div class="stats-section">
                <div class="stats-grid">
                    <div class="stat-box">
                        <div class="stat-number">${entryCount}</div>
                        <div class="stat-label">
                            <c:choose>
                                <c:when test="${not empty startDateDisplay}">
                                    Phiếu trong khoảng đã chọn
                                </c:when>
                                <c:otherwise>
                                    Tổng số phiếu nhập
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                    <div class="stat-box">
                        <div class="stat-number">
                            <c:choose>
                                <c:when test="${not empty allEntries && not empty allEntries[0]}">
                                    <fmt:formatDate value="${allEntries[0].receiptAt}" pattern="dd/MM/yyyy" />
                                </c:when>
                                <c:otherwise>
                                    <fmt:formatDate value="${entries[0].receiptAt}" pattern="dd/MM/yyyy" />
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="stat-label">Lần nhập gần nhất</div>
                    </div>
                </div>
            </div>
        </c:if>

        <!-- Section Title -->
        <div class="section-title">
            <h3>📋 Lịch Sử Nhập Hàng (${entryCount} phiếu)</h3>
        </div>

        <!-- Table Container -->
        <div class="table-container">
            <c:choose>
                <c:when test="${not empty entries}">
                    <table>
                        <thead>
                            <tr>
                                <th>Mã Phiếu</th>
                                <th>Ngày Nhập</th>
                                <th>Số HĐ NCC</th>
                                <th>Nhân Viên</th>
                                <th>Số Loại NL</th>
                                <th>Tổng Giá Trị (VNĐ)</th>
                                <th>Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${entries}" var="entry">
                                <tr>
                                    <td class="td-code">#${entry.code}</td>
                                    <td>
                                        <fmt:formatDate value="${entry.receiptAt}" pattern="dd/MM/yyyy HH:mm" />
                                    </td>
                                    <td>${not empty entry.supplierInvoiceNumber ? entry.supplierInvoiceNumber : '-'}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty entry.inventoryStaff}">
                                                ${entry.inventoryStaff.user.fullName}
                                            </c:when>
                                            <c:otherwise>-</c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="td-number">${entry.temporaryData['item_count']}</td>
                                    <td class="td-number" style="color: #4caf50;">
                                        <fmt:formatNumber value="${entry.temporaryData['total_value']}" pattern="#,###" /> ₫
                                    </td>
                                    <td style="text-align: center;">
                                        <a href="${pageContext.request.contextPath}/receipt/detail?receiptId=${entry.id}"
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
                        <div class="no-data-text">
                            <c:choose>
                                <c:when test="${not empty startDateDisplay}">
                                    Không có phiếu nhập nào từ ${startDateDisplay} đến ${endDateDisplay}
                                </c:when>
                                <c:otherwise>
                                    Chưa có phiếu nhập hàng nào từ nhà cung cấp này
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- Pagination - CHỈ HIỆN NẾU CÓ > 1 TRANG -->
        <c:if test="${not empty entries && totalPages > 1}">
            <div class="pagination-section">
                <div class="pagination">
                    <!-- Previous Button -->
                    <a href="?supplierId=${supplier.id}&startDate=${startDate}&endDate=${endDate}&page=${currentPage - 1}"
                       class="page-link ${currentPage == 1 ? 'disabled' : ''}">
                        ‹
                    </a>

                    <!-- Page Numbers -->
                    <c:choose>
                        <c:when test="${totalPages <= 7}">
                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <a href="?supplierId=${supplier.id}&startDate=${startDate}&endDate=${endDate}&page=${i}"
                                   class="page-link ${currentPage == i ? 'active' : ''}">
                                    ${i}
                                </a>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <a href="?supplierId=${supplier.id}&startDate=${startDate}&endDate=${endDate}&page=1"
                               class="page-link ${currentPage == 1 ? 'active' : ''}">1</a>

                            <c:if test="${currentPage > 4}">
                                <span class="page-link disabled">...</span>
                            </c:if>

                            <c:forEach begin="${currentPage - 2 > 1 ? currentPage - 2 : 2}"
                                       end="${currentPage + 2 < totalPages ? currentPage + 2 : totalPages - 1}"
                                       var="i">
                                <a href="?supplierId=${supplier.id}&startDate=${startDate}&endDate=${endDate}&page=${i}"
                                   class="page-link ${currentPage == i ? 'active' : ''}">
                                    ${i}
                                </a>
                            </c:forEach>

                            <c:if test="${currentPage < totalPages - 3}">
                                <span class="page-link disabled">...</span>
                            </c:if>

                            <a href="?supplierId=${supplier.id}&startDate=${startDate}&endDate=${endDate}&page=${totalPages}"
                               class="page-link ${currentPage == totalPages ? 'active' : ''}">
                                ${totalPages}
                            </a>
                        </c:otherwise>
                    </c:choose>

                    <!-- Next Button -->
                    <a href="?supplierId=${supplier.id}&startDate=${startDate}&endDate=${endDate}&page=${currentPage + 1}"
                       class="page-link ${currentPage == totalPages ? 'disabled' : ''}">
                        ›
                    </a>
                </div>

                <span class="page-info">
                    Trang ${currentPage}/${totalPages} (${entryCount} phiếu)
                </span>
            </div>
        </c:if>
    </div>
</body>
</html>
