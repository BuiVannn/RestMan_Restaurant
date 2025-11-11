<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hoá Đơn Nhập Hàng - ${receiptEntry.code}</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 15px;
            height: 100vh;
            overflow: hidden;
        }

        .invoice-container {
            height: calc(100vh - 30px);
            background: white;
            border-radius: 12px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.15);
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        /* Header Actions */
        .invoice-actions {
            background: #f8f9fa;
            padding: 10px 25px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 2px solid #e0e0e0;
            flex-shrink: 0;
        }

        .back-link {
            display: inline-flex;
            align-items: center;
            gap: 6px;
            padding: 7px 14px;
            background: white;
            color: #1e88e5;
            text-decoration: none;
            border-radius: 6px;
            font-weight: 600;
            font-size: 12px;
            transition: all 0.3s;
            border: 1px solid #1e88e5;
        }

        .back-link:hover {
            background: #1e88e5;
            color: white;
        }

        .btn-print {
            display: inline-flex;
            align-items: center;
            gap: 6px;
            padding: 7px 18px;
            background: #4caf50;
            color: white;
            border: none;
            border-radius: 6px;
            font-weight: 600;
            font-size: 12px;
            cursor: pointer;
            transition: all 0.3s;
        }

        .btn-print:hover {
            background: #45a049;
            transform: translateY(-1px);
            box-shadow: 0 4px 12px rgba(76,175,80,0.3);
        }

        /* Main Content - 2 Column Layout */
        .invoice-content {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
            padding: 15px 20px;
            flex: 1;
            overflow: hidden;
        }

        /* Left Column - NO SCROLL */
        .left-column {
            display: flex;
            flex-direction: column;
            gap: 10px;
            overflow: hidden;
        }

        /* Right Column */
        .right-column {
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        /* Invoice Header Compact */
        .invoice-header {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 12px 15px;
            border-radius: 8px;
            color: white;
        }

        .invoice-header h1 {
            font-size: 18px;
            margin-bottom: 3px;
        }

        .invoice-code {
            font-size: 15px;
            font-weight: 700;
            margin-bottom: 3px;
        }

        .invoice-date {
            font-size: 11px;
            opacity: 0.9;
        }

        /* Info Boxes Compact */
        .info-box {
            background: #f8f9fa;
            padding: 10px 12px;
            border-radius: 6px;
            border-left: 3px solid #1e88e5;
        }

        .info-box h3 {
            color: #1565c0;
            font-size: 11px;
            margin-bottom: 6px;
            font-weight: 600;
            text-transform: uppercase;
        }

        .info-box p {
            color: #666;
            font-size: 11px;
            line-height: 1.4;
            margin: 2px 0;
        }

        .info-box strong {
            color: #333;
            min-width: 75px;
            display: inline-block;
        }

        /* Totals Box */
        .totals-box {
            background: #f8f9fa;
            padding: 10px 12px;
            border-radius: 6px;
            border: 2px solid #1e88e5;
        }

        .totals-box h3 {
            color: #1565c0;
            font-size: 11px;
            margin-bottom: 8px;
            font-weight: 600;
            text-transform: uppercase;
        }

        .total-row {
            display: flex;
            justify-content: space-between;
            padding: 4px 0;
            font-size: 11px;
        }

        .total-row.subtotal {
            border-bottom: 1px solid #ddd;
            padding-bottom: 6px;
            margin-bottom: 6px;
        }

        .total-row.grand-total {
            border-top: 2px solid #1e88e5;
            margin-top: 6px;
            padding-top: 8px;
            font-size: 14px;
            font-weight: 700;
            color: #1e88e5;
        }

        .total-label {
            color: #666;
        }

        .total-value {
            font-weight: 600;
            text-align: right;
        }

        /* Items Section */
        .items-section {
            flex: 1;
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        .items-section h3 {
            color: #1565c0;
            font-size: 13px;
            margin-bottom: 8px;
            padding-bottom: 6px;
            border-bottom: 2px solid #1e88e5;
        }

        .items-table-container {
            flex: 1;
            overflow-y: auto;
        }

        table {
            width: 100%;
            border-collapse: separate;
            border-spacing: 0;
            font-size: 12px;
            border: 1px solid #e0e0e0;
            border-radius: 8px;
            overflow: hidden;
        }

        table thead {
            position: sticky;
            top: 0;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            z-index: 10;
        }

        table th {
            padding: 10px 8px;
            font-size: 11px;
            font-weight: 600;
            text-transform: uppercase;
            border-right: 1px solid rgba(255,255,255,0.2);
        }

        table th:last-child {
            border-right: none;
        }

        table th:nth-child(1) { text-align: center; width: 35px; }
        table th:nth-child(2) { text-align: left; }
        table th:nth-child(3) { text-align: right; width: 70px; }
        table th:nth-child(4) { text-align: center; width: 50px; }
        table th:nth-child(5) { text-align: right; width: 90px; }
        table th:nth-child(6) { text-align: right; width: 100px; }

        table td {
            padding: 10px 8px;
            border-bottom: 1px solid #f0f0f0;
            border-right: 1px solid #f0f0f0;
            font-size: 12px;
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

        .td-center {
            text-align: center;
        }

        .td-right {
            text-align: right;
            font-weight: 600;
        }

        .td-currency {
            text-align: right;
            font-weight: 600;
            color: #2e7d32;
        }

        /* Scrollbar */
        .items-table-container::-webkit-scrollbar {
            width: 6px;
        }

        .items-table-container::-webkit-scrollbar-track {
            background: #f1f1f1;
            border-radius: 10px;
        }

        .items-table-container::-webkit-scrollbar-thumb {
            background: #1e88e5;
            border-radius: 10px;
        }

        .items-table-container::-webkit-scrollbar-thumb:hover {
            background: #1565c0;
        }

        /* Print Styles */
        @media print {
            body {
                background: white;
                padding: 0;
                height: auto;
            }

            .invoice-actions {
                display: none;
            }

            .invoice-container {
                box-shadow: none;
                border-radius: 0;
                height: auto;
            }

            .invoice-content {
                display: block;
                overflow: visible;
            }

            .left-column,
            .right-column {
                overflow: visible;
            }
        }
    </style>
</head>
<body>
    <div class="invoice-container">
        <!-- Actions Bar -->
        <div class="invoice-actions">
            <a href="javascript:history.back()" class="back-link">
                <span>←</span>
                <span>Quay lại</span>
            </a>
            <button class="btn-print" onclick="window.print()">
                <span>🖨️</span>
                <span>In Hoá Đơn</span>
            </button>
        </div>

        <!-- Invoice Content - 2 Columns -->
        <div class="invoice-content">
            <!-- Left Column: Info - NO SCROLL -->
            <div class="left-column">
                <!-- Invoice Header -->
                <div class="invoice-header">
                    <h1>🍽️ RestMan Restaurant</h1>
                    <div class="invoice-code">HOÁ ĐƠN NHẬP: ${receiptEntry.code}</div>
                    <div class="invoice-date">
                        <fmt:formatDate value="${receiptEntry.receiptAt}" pattern="dd/MM/yyyy HH:mm"/>
                    </div>
                </div>

                <!-- Supplier Info -->
                <div class="info-box">
                    <h3>🏢 Nhà Cung Cấp</h3>
                    <p><strong>Tên:</strong> ${receiptEntry.supplier.name}</p>
                    <p><strong>SĐT:</strong> ${receiptEntry.supplier.phone}</p>
                    <p><strong>Email:</strong> ${receiptEntry.supplier.email}</p>
                    <p><strong>Địa chỉ:</strong> ${receiptEntry.supplier.address}</p>
                </div>

                <!-- Receipt Info -->
                <div class="info-box">
                    <h3>📋 Thông Tin Phiếu</h3>
                    <p><strong>Nhân viên:</strong>
                        <c:choose>
                            <c:when test="${not empty receiptEntry.inventoryStaff}">
                                ${receiptEntry.inventoryStaff.user.fullName}
                            </c:when>
                            <c:otherwise>-</c:otherwise>
                        </c:choose>
                    </p>
                    <p><strong>Số HĐ NCC:</strong> ${not empty receiptEntry.supplierInvoiceNumber ? receiptEntry.supplierInvoiceNumber : '-'}</p>
                    <p><strong>Thuế:</strong> ${receiptEntry.tax}%</p>
                    <p><strong>Giảm giá:</strong> <fmt:formatNumber value="${receiptEntry.discount}" pattern="#,###"/> ₫</p>
                </div>

                <!-- Totals -->
                <div class="totals-box">
                    <h3>💰 Tổng Kết</h3>

                    <c:set var="subtotal" value="0" />
                    <c:forEach items="${items}" var="item">
                        <c:set var="subtotal" value="${subtotal + (item.quantity * item.unitPrice)}" />
                    </c:forEach>

                    <div class="total-row subtotal">
                        <span class="total-label">Tạm tính:</span>
                        <span class="total-value">
                            <fmt:formatNumber value="${subtotal}" pattern="#,###"/> ₫
                        </span>
                    </div>

                    <c:set var="taxAmount" value="${subtotal * receiptEntry.tax / 100}" />
                    <div class="total-row">
                        <span class="total-label">Thuế (${receiptEntry.tax}%):</span>
                        <span class="total-value">
                            <fmt:formatNumber value="${taxAmount}" pattern="#,###"/> ₫
                        </span>
                    </div>

                    <div class="total-row">
                        <span class="total-label">Giảm giá:</span>
                        <span class="total-value" style="color: #f44336;">
                            - <fmt:formatNumber value="${receiptEntry.discount}" pattern="#,###"/> ₫
                        </span>
                    </div>

                    <c:set var="grandTotal" value="${subtotal + taxAmount - receiptEntry.discount}" />
                    <div class="total-row grand-total">
                        <span class="total-label">TỔNG CỘNG:</span>
                        <span class="total-value">
                            <fmt:formatNumber value="${grandTotal}" pattern="#,###"/> ₫
                        </span>
                    </div>
                </div>
            </div>

            <!-- Right Column: Items Table -->
            <div class="right-column">
                <div class="items-section">
                    <h3>📦 Chi Tiết Nguyên Liệu (${itemCount} loại)</h3>

                    <div class="items-table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>STT</th>
                                    <th>Tên Nguyên Liệu</th>
                                    <th>Số Lượng</th>
                                    <th>ĐVT</th>
                                    <th>Đơn Giá</th>
                                    <th>Thành Tiền</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${items}" var="item" varStatus="status">
                                    <tr>
                                        <td class="td-center">${status.count}</td>
                                        <td><strong>${item.ingredient.name}</strong></td>
                                        <td class="td-right">
                                            <fmt:formatNumber value="${item.quantity}" pattern="#,###.##"/>
                                        </td>
                                        <td class="td-center">${item.ingredient.unit}</td>
                                        <td class="td-right">
                                            <fmt:formatNumber value="${item.unitPrice}" pattern="#,###"/> ₫
                                        </td>
                                        <td class="td-currency">
                                            <fmt:formatNumber value="${item.quantity * item.unitPrice}" pattern="#,###"/> ₫
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
