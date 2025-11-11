<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chi Tiết Phiếu Nhập - RestMan</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            height: 100vh;
            overflow: hidden;
            padding: 15px;
            color: #333;
        }

        .container {
            height: calc(100vh - 30px);
            background: #ffffff;
            border-radius: 14px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.12);
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        /* Header */
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 18px 25px;
            border-bottom: 2px solid #f0f0f0;
            background-color: #f8fdfc;
            flex-shrink: 0;
        }

        .header-left h1 {
            color: #1565c0;
            font-size: 24px;
            margin-bottom: 4px;
        }

        .header-left .subtitle {
            color: #777;
            font-size: 13px;
        }

        .header-actions {
            display: flex;
            gap: 10px;
        }

        .back-link {
            display: inline-flex;
            align-items: center;
            gap: 6px;
            padding: 8px 15px;
            background: #e3f2fd;
            color: #1565c0;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 600;
            font-size: 13px;
            transition: all 0.3s;
            border: 1px solid #bbdefb;
        }

        .back-link:hover {
            background: #1565c0;
            color: white;
        }

        .btn-invoice {
            display: inline-flex;
            align-items: center;
            gap: 6px;
            padding: 8px 15px;
            background: #ff9800;
            color: white;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 600;
            font-size: 13px;
            transition: all 0.3s;
            border: 1px solid #ff9800;
        }

        .btn-invoice:hover {
            background: #f57c00;
            transform: translateY(-1px);
            box-shadow: 0 4px 12px rgba(255,152,0,0.3);
        }

        /* Receipt Header Card */
        .receipt-section {
            padding: 20px 25px;
            flex-shrink: 0;
        }

        .receipt-card {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 20px;
            border-radius: 12px;
            color: white;
        }

        .receipt-card h2 {
            font-size: 20px;
            margin-bottom: 15px;
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .info-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
            font-size: 13px;
        }

        .info-section h3 {
            font-size: 14px;
            margin-bottom: 10px;
            opacity: 0.9;
            border-bottom: 1px solid rgba(255, 255, 255, 0.3);
            padding-bottom: 5px;
        }

        .info-item {
            display: flex;
            gap: 8px;
            margin: 6px 0;
        }

        .info-label {
            font-weight: 600;
            opacity: 0.9;
            min-width: 110px;
        }

        /* Summary Stats */
        .summary-section {
            padding: 10px 25px;
            flex-shrink: 0;
        }

        .summary-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 15px;
        }

        .summary-box {
            background: #f8f9fa;
            padding: 12px;
            border-radius: 10px;
            text-align: center;
            border: 1px solid #e0e0e0;
            transition: all 0.3s;
        }

        .summary-box:hover {
            background: #e3f2fd;
        }

        .summary-number {
            font-size: 20px;
            font-weight: 700;
            color: #1e88e5;
            margin-bottom: 4px;
        }

        .summary-label {
            font-size: 11px;
            color: #555;
            font-weight: 600;
        }

        /* Section Title */
        .section-title {
            padding: 15px 25px 10px 25px;
            flex-shrink: 0;
            background-color: #f8fdfc;
        }

        .section-title h3 {
            color: #1565c0;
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
            border-radius: 10px;
            overflow: hidden;
        }

        table thead {
            position: sticky;
            top: 0;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            z-index: 10;
        }

        .has-pagination table thead {
            position: static;
        }

        table th {
            padding: 12px;
            font-weight: 600;
            font-size: 12px;
            text-transform: uppercase;
            letter-spacing: 0.3px;
            border-right: 1px solid rgba(255, 255, 255, 0.3);
            border-bottom: 2px solid rgba(255, 255, 255, 0.4);
        }

        table th:last-child {
            border-right: none;
        }

        /* Căn chỉnh header */
        table th:nth-child(1),
        table th:nth-child(2),
        table th:nth-child(3),
        table th:nth-child(5),
        table th:nth-child(8) {
            text-align: left;
        }

        table th:nth-child(4),
        table th:nth-child(6),
        table th:nth-child(7) {
            text-align: right;
        }

        table td {
            padding: 12px;
            border-bottom: 1px solid #edf4f3;
            border-right: 1px solid #edf4f3;
            color: #333;
            background-color: #ffffff;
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

        .td-number {
            text-align: right;
            font-weight: 600;
            color: #333;
        }

        .td-currency {
            text-align: right;
            font-weight: 600;
            color: #2e7d32;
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

        @media print {
            body {
                background: white;
                padding: 0;
            }
            .container {
                height: auto;
                box-shadow: none;
            }
            .header-actions, .pagination-section {
                display: none;
            }
        }
    </style>
</head>
<body>
    <div class="container ${totalPages > 1 ? 'has-pagination' : ''}">
        <!-- Header -->
        <div class="header">
            <div class="header-left">
                <h1>📋 Chi Tiết Phiếu Nhập</h1>
                <p class="subtitle">Thông tin chi tiết về phiếu nhập hàng</p>
            </div>
            <div class="header-actions">
                <a href="${pageContext.request.contextPath}/invoice/entry?receiptId=${receiptEntry.id}"
                   class="btn-invoice">
                    <span>📄</span>
                    <span>Xem Hoá Đơn</span>
                </a>
                <a href="javascript:history.back()" class="back-link">
                    <span>←</span>
                    <span>Quay lại</span>
                </a>
            </div>
        </div>

        <!-- Receipt Info Card -->
        <div class="receipt-section">
            <div class="receipt-card">
                <h2>
                    <span>📦</span>
                    <span>Phiếu Nhập: ${receiptEntry.code}</span>
                </h2>
                <div class="info-grid">
                    <div class="info-section">
                        <h3>Thông Tin Phiếu</h3>
                        <div class="info-item">
                            <span class="info-label">📅 Ngày nhập:</span>
                            <span><fmt:formatDate value="${receiptEntry.receiptAt}" pattern="dd/MM/yyyy HH:mm"/></span>
                        </div>
                        <div class="info-item">
                            <span class="info-label">📄 SĐ HĐ NCC:</span>
                            <span>${not empty receiptEntry.supplierInvoiceNumber ? receiptEntry.supplierInvoiceNumber : '-'}</span>
                        </div>
                        <div class="info-item">
                            <span class="info-label">💰 Thuế:</span>
                            <span>${receiptEntry.tax}%</span>
                        </div>
                        <div class="info-item">
                            <span class="info-label">🎁 Giảm giá:</span>
                            <span><fmt:formatNumber value="${receiptEntry.discount}" pattern="#,###"/> ₫</span>
                        </div>
                    </div>

                    <div class="info-section">
                        <h3>Nhà Cung Cấp & Nhân Viên</h3>
                        <div class="info-item">
                            <span class="info-label">🏢 NCC:</span>
                            <span>${receiptEntry.supplier.name}</span>
                        </div>
                        <div class="info-item">
                            <span class="info-label">📞 SĐT NCC:</span>
                            <span>${receiptEntry.supplier.phone}</span>
                        </div>
                        <div class="info-item">
                            <span class="info-label">👤 Nhân viên:</span>
                            <span>
                                <c:choose>
                                    <c:when test="${not empty receiptEntry.inventoryStaff}">
                                        ${receiptEntry.inventoryStaff.user.fullName}
                                    </c:when>
                                    <c:otherwise>-</c:otherwise>
                                </c:choose>
                            </span>
                        </div>
                        <div class="info-item">
                            <span class="info-label">📧 Email NV:</span>
                            <span>
                                <c:choose>
                                    <c:when test="${not empty receiptEntry.inventoryStaff}">
                                        ${receiptEntry.inventoryStaff.user.email}
                                    </c:when>
                                    <c:otherwise>-</c:otherwise>
                                </c:choose>
                            </span>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Summary Stats - GIỮ NGUYÊN LOGIC, dùng allItems nếu có -->
        <div class="summary-section">
            <div class="summary-grid">
                <div class="summary-box">
                    <div class="summary-number">${itemCount}</div>
                    <div class="summary-label">Loại nguyên liệu</div>
                </div>
                <div class="summary-box">
                    <div class="summary-number">
                        <c:set var="totalQty" value="0" />
                        <c:choose>
                            <c:when test="${not empty allItems}">
                                <c:forEach items="${allItems}" var="item">
                                    <c:set var="totalQty" value="${totalQty + item.quantity}" />
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <c:forEach items="${items}" var="item">
                                    <c:set var="totalQty" value="${totalQty + item.quantity}" />
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                        <fmt:formatNumber value="${totalQty}" pattern="#,###" />
                    </div>
                    <div class="summary-label">Tổng số lượng</div>
                </div>
                <div class="summary-box">
                    <div class="summary-number" style="font-size: 18px;">
                        <c:set var="totalValue" value="0" />
                        <c:choose>
                            <c:when test="${not empty allItems}">
                                <c:forEach items="${allItems}" var="item">
                                    <c:set var="totalValue" value="${totalValue + (item.quantity * item.unitPrice)}" />
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <c:forEach items="${items}" var="item">
                                    <c:set var="totalValue" value="${totalValue + (item.quantity * item.unitPrice)}" />
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                        <fmt:formatNumber value="${totalValue}" pattern="#,###" /> ₫
                    </div>
                    <div class="summary-label">Tổng giá trị</div>
                </div>
            </div>
        </div>

        <!-- Section Title -->
        <div class="section-title">
            <h3>🥦 Danh Sách Nguyên Liệu (${itemCount} loại)</h3>
        </div>

        <!-- Table Container -->
        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>STT</th>
                        <th>Tên Nguyên Liệu</th>
                        <th>Loại</th>
                        <th>Số Lượng</th>
                        <th>Đơn vị</th>
                        <th>Đơn Giá</th>
                        <th>Thành Tiền</th>
                        <th>Hạn Dùng</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${items}" var="item" varStatus="status">
                        <tr>
                            <td style="text-align: center;">${(currentPage != null && currentPage > 0) ? (currentPage - 1) * pageSize + status.count : status.count}</td>
                            <td><strong>${item.ingredient.name}</strong></td>
                            <td>${item.ingredient.category}</td>
                            <td class="td-number">
                                <fmt:formatNumber value="${item.quantity}" pattern="#,###"/>
                            </td>
                            <td>${item.ingredient.unit}</td>
                            <td class="td-number">
                                <fmt:formatNumber value="${item.unitPrice}" pattern="#,###"/> ₫
                            </td>
                            <td class="td-currency">
                                <fmt:formatNumber value="${item.quantity * item.unitPrice}" pattern="#,###"/> ₫
                            </td>
                            <td style="text-align: center;">
                                <c:choose>
                                    <c:when test="${not empty item.expiryDate}">
                                        <fmt:formatDate value="${item.expiryDate}" pattern="dd/MM/yyyy"/>
                                    </c:when>
                                    <c:otherwise>-</c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- Pagination - CHỈ HIỆN NẾU CÓ > 1 TRANG -->
        <c:if test="${totalPages > 1}">
            <div class="pagination-section">
                <div class="pagination">
                    <!-- Previous -->
                    <a href="?receiptId=${receiptEntry.id}&page=${currentPage - 1}"
                       class="page-link ${currentPage == 1 ? 'disabled' : ''}">‹</a>

                    <!-- Pages -->
                    <c:choose>
                        <c:when test="${totalPages <= 7}">
                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <a href="?receiptId=${receiptEntry.id}&page=${i}"
                                   class="page-link ${currentPage == i ? 'active' : ''}">${i}</a>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <a href="?receiptId=${receiptEntry.id}&page=1"
                               class="page-link ${currentPage == 1 ? 'active' : ''}">1</a>
                            <c:if test="${currentPage > 4}">
                                <span class="page-link disabled">...</span>
                            </c:if>
                            <c:forEach begin="${currentPage - 2 > 1 ? currentPage - 2 : 2}"
                                       end="${currentPage + 2 < totalPages ? currentPage + 2 : totalPages - 1}" var="i">
                                <a href="?receiptId=${receiptEntry.id}&page=${i}"
                                   class="page-link ${currentPage == i ? 'active' : ''}">${i}</a>
                            </c:forEach>
                            <c:if test="${currentPage < totalPages - 3}">
                                <span class="page-link disabled">...</span>
                            </c:if>
                            <a href="?receiptId=${receiptEntry.id}&page=${totalPages}"
                               class="page-link ${currentPage == totalPages ? 'active' : ''}">${totalPages}</a>
                        </c:otherwise>
                    </c:choose>

                    <!-- Next -->
                    <a href="?receiptId=${receiptEntry.id}&page=${currentPage + 1}"
                       class="page-link ${currentPage == totalPages ? 'disabled' : ''}">›</a>
                </div>

                <span class="page-info">Trang ${currentPage}/${totalPages} (${itemCount} loại)</span>
            </div>
        </c:if>
    </div>
</body>
</html>
