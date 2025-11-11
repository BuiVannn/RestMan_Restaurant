package buivan.pttk.servlet;

import buivan.pttk.dao.ReceiptEntryDAO;
import buivan.pttk.dao.SupplierDAO;
import buivan.pttk.model.ReceiptEntry;
import buivan.pttk.model.Supplier;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Servlet xem chi tiết nhà cung cấp và danh sách phiếu nhập
 */
@WebServlet("/supplier/detail")
public class SupplierDetailServlet extends HttpServlet {
    private SupplierDAO supplierDAO;
    private ReceiptEntryDAO receiptEntryDAO;
    private static final int PAGE_SIZE = 5; // Số phiếu nhập mỗi trang

    @Override
    public void init() {
        supplierDAO = new SupplierDAO();
        receiptEntryDAO = new ReceiptEntryDAO();
        System.out.println("✅ SupplierDetailServlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String supplierIdStr = request.getParameter("supplierId");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        String pageStr = request.getParameter("page");

        // Parse page number
        int currentPage = 1;
        if (pageStr != null && !pageStr.trim().isEmpty()) {
            try {
                currentPage = Integer.parseInt(pageStr);
                if (currentPage < 1) currentPage = 1;
            } catch (NumberFormatException e) {
                currentPage = 1;
            }
        }

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📋 SupplierDetailServlet");
        System.out.println("   supplierId: " + supplierIdStr);
        System.out.println("   startDate: " + startDateStr);
        System.out.println("   endDate: " + endDateStr);
        System.out.println("   page: " + currentPage);

        if (supplierIdStr == null || supplierIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu supplierId");
            return;
        }

        try {
            int supplierId = Integer.parseInt(supplierIdStr.trim());

            // Lấy thông tin supplier
            Supplier supplier = supplierDAO.getSupplierById(supplierId);

            if (supplier == null) {
                System.out.println("⚠️ Không tìm thấy supplier với ID: " + supplierId);
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Không tìm thấy nhà cung cấp với ID: " + supplierId);
                return;
            }

            System.out.println("✅ Tìm thấy supplier: " + supplier.getName());

            // Format HTML5 date input: yyyy-MM-dd
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
            // Format hiển thị: dd/MM/yyyy
            SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");

            List<ReceiptEntry> allEntries;
            String startDateDisplay = null;
            String endDateDisplay = null;

            // Lấy TOÀN BỘ danh sách phiếu nhập
            if (startDateStr != null && endDateStr != null &&
                    !startDateStr.trim().isEmpty() && !endDateStr.trim().isEmpty()) {

                // Parse từ HTML input (yyyy-MM-dd)
                Date startDate = inputFormat.parse(startDateStr);
                Date endDate = inputFormat.parse(endDateStr);

                // Format để hiển thị (dd/MM/yyyy)
                startDateDisplay = displayFormat.format(startDate);
                endDateDisplay = displayFormat.format(endDate);

                // Lấy phiếu nhập THEO KHOẢNG THỜI GIAN
                allEntries = receiptEntryDAO.getEntriesBySupplierId(supplierId, startDate, endDate);

                System.out.println("📅 Filter từ " + startDateDisplay + " đến " + endDateDisplay);

            } else {
                // Lấy TẤT CẢ phiếu nhập nếu không có filter
                allEntries = receiptEntryDAO.getEntriesBySupplierId(supplierId);
                System.out.println("📅 Không filter theo thời gian - lấy tất cả");
            }

            // Tính toán phân trang
            int totalRecords = (allEntries != null) ? allEntries.size() : 0;
            int totalPages = (int) Math.ceil((double) totalRecords / PAGE_SIZE);

            // Đảm bảo currentPage không vượt quá totalPages
            if (currentPage > totalPages && totalPages > 0) {
                currentPage = totalPages;
            }

            // Lấy data cho trang hiện tại
            List<ReceiptEntry> pagedEntries;
            if (totalRecords > 0) {
                int fromIndex = (currentPage - 1) * PAGE_SIZE;
                int toIndex = Math.min(fromIndex + PAGE_SIZE, totalRecords);
                pagedEntries = allEntries.subList(fromIndex, toIndex);
            } else {
                pagedEntries = allEntries;
            }

            System.out.println("📊 Total entries: " + totalRecords);
            System.out.println("   Current page: " + currentPage + "/" + totalPages);
            System.out.println("   Showing: " + (pagedEntries != null ? pagedEntries.size() : 0) + " entries");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

            // Set attributes
            request.setAttribute("supplier", supplier);
            request.setAttribute("entries", pagedEntries);              // Data trang hiện tại
            request.setAttribute("allEntries", allEntries);             // Toàn bộ data (cho stats)
            request.setAttribute("entryCount", totalRecords);           // Tổng số phiếu
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("pageSize", PAGE_SIZE);
            request.setAttribute("totalRecords", totalRecords);
            request.setAttribute("startDate", startDateStr);            // yyyy-MM-dd
            request.setAttribute("endDate", endDateStr);                // yyyy-MM-dd
            request.setAttribute("startDateDisplay", startDateDisplay); // dd/MM/yyyy
            request.setAttribute("endDateDisplay", endDateDisplay);     // dd/MM/yyyy

            // Forward đến JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("/view/manager/ViewDetailSupplier.jsp");
            dispatcher.forward(request, response);

        } catch (ParseException e) {
            System.err.println("❌ Lỗi parse date: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Định dạng ngày không hợp lệ");

        } catch (NumberFormatException e) {
            System.err.println("❌ Invalid supplierId format: " + supplierIdStr);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "supplierId không hợp lệ");

        } catch (Exception e) {
            System.err.println("❌ Error in SupplierDetailServlet: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
        }
    }
}


//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.ReceiptEntryDAO;
//import buivan.pttk.dao.SupplierDAO;
//import buivan.pttk.model.ReceiptEntry;
//import buivan.pttk.model.Supplier;
//
//import javax.servlet.*;
//import javax.servlet.http.*;
//import javax.servlet.annotation.WebServlet;
//import java.io.IOException;
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//import java.util.List;
//
///**
// * Servlet xem chi tiết nhà cung cấp và danh sách phiếu nhập
// */
//@WebServlet("/supplier/detail")
//public class SupplierDetailServlet extends HttpServlet {
//    private SupplierDAO supplierDAO;
//    private ReceiptEntryDAO receiptEntryDAO;
//
//    @Override
//    public void init() {
//        supplierDAO = new SupplierDAO();
//        receiptEntryDAO = new ReceiptEntryDAO();
//        System.out.println("✅ SupplierDetailServlet initialized");
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // Set encoding
//        request.setCharacterEncoding("UTF-8");
//        response.setCharacterEncoding("UTF-8");
//
//        String supplierIdStr = request.getParameter("supplierId");
//        String startDateStr = request.getParameter("startDate");
//        String endDateStr = request.getParameter("endDate");
//
//        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//        System.out.println("📋 SupplierDetailServlet");
//        System.out.println("   supplierId: " + supplierIdStr);
//        System.out.println("   startDate: " + startDateStr);
//        System.out.println("   endDate: " + endDateStr);
//
//        if (supplierIdStr == null || supplierIdStr.trim().isEmpty()) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu supplierId");
//            return;
//        }
//
//        try {
//            int supplierId = Integer.parseInt(supplierIdStr.trim());
//
//            // Lấy thông tin supplier
//            Supplier supplier = supplierDAO.getSupplierById(supplierId);
//
//            if (supplier == null) {
//                System.out.println("⚠️ Không tìm thấy supplier với ID: " + supplierId);
//                response.sendError(HttpServletResponse.SC_NOT_FOUND,
//                        "Không tìm thấy nhà cung cấp với ID: " + supplierId);
//                return;
//            }
//
//            System.out.println("✅ Tìm thấy supplier: " + supplier.getName());
//
//            // Format HTML5 date input: yyyy-MM-dd
//            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
//            // Format hiển thị: dd/MM/yyyy
//            SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");
//
//            List<ReceiptEntry> entries;
//            String startDateDisplay = null;
//            String endDateDisplay = null;
//
//            // Lấy danh sách phiếu nhập
//            if (startDateStr != null && endDateStr != null &&
//                    !startDateStr.trim().isEmpty() && !endDateStr.trim().isEmpty()) {
//
//                // Parse từ HTML input (yyyy-MM-dd)
//                Date startDate = inputFormat.parse(startDateStr);
//                Date endDate = inputFormat.parse(endDateStr);
//
//                // Format để hiển thị (dd/MM/yyyy)
//                startDateDisplay = displayFormat.format(startDate);
//                endDateDisplay = displayFormat.format(endDate);
//
//                // Lấy phiếu nhập THEO KHOẢNG THỜI GIAN
//                entries = receiptEntryDAO.getEntriesBySupplierId(supplierId, startDate, endDate);
//
//                System.out.println("📅 Filter từ " + startDateDisplay + " đến " + endDateDisplay);
//
//            } else {
//                // Lấy TẤT CẢ phiếu nhập nếu không có filter
//                entries = receiptEntryDAO.getEntriesBySupplierId(supplierId);
//                System.out.println("📅 Không filter theo thời gian - lấy tất cả");
//            }
//
//            System.out.println("📊 Số phiếu nhập: " + (entries != null ? entries.size() : 0));
//            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//
//            // Set attributes
//            request.setAttribute("supplier", supplier);
//            request.setAttribute("entries", entries);
//            request.setAttribute("entryCount", entries != null ? entries.size() : 0);
//            request.setAttribute("startDate", startDateStr);           // yyyy-MM-dd
//            request.setAttribute("endDate", endDateStr);               // yyyy-MM-dd
//            request.setAttribute("startDateDisplay", startDateDisplay); // dd/MM/yyyy
//            request.setAttribute("endDateDisplay", endDateDisplay);     // dd/MM/yyyy
//
//            // Forward đến JSP
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewDetailSupplier.jsp");
//            dispatcher.forward(request, response);
//
//        } catch (ParseException e) {
//            System.err.println("❌ Lỗi parse date: " + e.getMessage());
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Định dạng ngày không hợp lệ");
//
//        } catch (NumberFormatException e) {
//            System.err.println("❌ Invalid supplierId format: " + supplierIdStr);
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "supplierId không hợp lệ");
//
//        } catch (Exception e) {
//            System.err.println("❌ Error in SupplierDetailServlet: " + e.getMessage());
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
//        }
//    }
//}
//


//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.ReceiptEntryDAO;
//import buivan.pttk.dao.SupplierDAO;
//import buivan.pttk.model.ReceiptEntry;
//import buivan.pttk.model.Supplier;
//
//import javax.servlet.*;
//import javax.servlet.http.*;
//import javax.servlet.annotation.WebServlet;
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/supplier/detail")
//public class SupplierDetailServlet extends HttpServlet {
//    private SupplierDAO supplierDAO;
//    private ReceiptEntryDAO receiptEntryDAO;
//
//    @Override
//    public void init() {
//        System.out.println("SupplierDetailServlet initialized");
//        supplierDAO = new SupplierDAO();
//        receiptEntryDAO = new ReceiptEntryDAO();
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        System.out.println("SupplierDetailServlet doGet called");
//
//        String supplierIdStr = request.getParameter("supplierId");
//
//        if (supplierIdStr == null || supplierIdStr.isEmpty()) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu supplierId");
//            return;
//        }
//
//        try {
//            int supplierId = Integer.parseInt(supplierIdStr);
//            System.out.println("Getting details for supplierId: " + supplierId);
//
//            // Lấy thông tin supplier
//            Supplier supplier = supplierDAO.getSupplierById(supplierId);
//
//            if (supplier == null) {
//                response.sendError(HttpServletResponse.SC_NOT_FOUND,
//                        "Không tìm thấy nhà cung cấp với ID: " + supplierId);
//                return;
//            }
//
//            // Lấy danh sách phiếu nhập của supplier
//            List<ReceiptEntry> entryList = receiptEntryDAO.getEntriesBySupplierId(supplierId);
//
//            System.out.println("Found " + (entryList != null ? entryList.size() : 0) + " receipt entries");
//
//            // Set attributes
//            request.setAttribute("supplier", supplier);
//            request.setAttribute("entryList", entryList);
//
//            // Forward đến JSP
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewDetailSupplier.jsp");
//            dispatcher.forward(request, response);
//
//        } catch (NumberFormatException e) {
//            System.err.println("Invalid supplierId format: " + supplierIdStr);
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "supplierId không hợp lệ");
//        } catch (Exception e) {
//            System.err.println("Error in SupplierDetailServlet: " + e.getMessage());
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
//        }
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        doGet(request, response);
//    }
//}
