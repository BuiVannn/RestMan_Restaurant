package buivan.pttk.servlet;

import buivan.pttk.dao.ReceiptEntryDAO;
import buivan.pttk.dao.ReceiptEntryItemDAO;
import buivan.pttk.model.ReceiptEntry;
import buivan.pttk.model.ReceiptEntryItem;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

/**
 * Servlet xem chi tiết phiếu nhập và danh sách nguyên liệu
 */
@WebServlet("/receipt/detail")
public class ReceiptEntryServlet extends HttpServlet {
    private ReceiptEntryDAO receiptEntryDAO;
    private ReceiptEntryItemDAO receiptEntryItemDAO;
    private static final int PAGE_SIZE = 10; // Số nguyên liệu mỗi trang

    @Override
    public void init() {
        receiptEntryDAO = new ReceiptEntryDAO();
        receiptEntryItemDAO = new ReceiptEntryItemDAO();
        System.out.println("✅ ReceiptEntryServlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String receiptIdStr = request.getParameter("receiptId");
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
        System.out.println("📦 ReceiptEntryServlet");
        System.out.println("   receiptId: " + receiptIdStr);
        System.out.println("   page: " + currentPage);

        if (receiptIdStr == null || receiptIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu receiptId");
            return;
        }

        try {
            int receiptId = Integer.parseInt(receiptIdStr.trim());

            // Lấy thông tin phiếu nhập (đã có Supplier và InventoryStaff từ JOIN)
            ReceiptEntry receiptEntry = receiptEntryDAO.getEntryDetailById(receiptId);

            if (receiptEntry == null) {
                System.out.println("⚠️ Không tìm thấy phiếu nhập với ID: " + receiptId);
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Không tìm thấy phiếu nhập với ID: " + receiptId);
                return;
            }

            System.out.println("✅ Tìm thấy phiếu: " + receiptEntry.getCode());

            // Lấy TOÀN BỘ danh sách items (đã có Ingredient từ JOIN)
            List<ReceiptEntryItem> allItems = receiptEntryItemDAO.getItemsByReceiptEntryId(receiptId);

            // Tính toán phân trang
            int totalRecords = (allItems != null) ? allItems.size() : 0;
            int totalPages = (int) Math.ceil((double) totalRecords / PAGE_SIZE);

            // Đảm bảo currentPage không vượt quá totalPages
            if (currentPage > totalPages && totalPages > 0) {
                currentPage = totalPages;
            }

            // Lấy data cho trang hiện tại
            List<ReceiptEntryItem> pagedItems;
            if (totalRecords > 0) {
                int fromIndex = (currentPage - 1) * PAGE_SIZE;
                int toIndex = Math.min(fromIndex + PAGE_SIZE, totalRecords);
                pagedItems = allItems.subList(fromIndex, toIndex);
            } else {
                pagedItems = allItems;
            }

            System.out.println("📊 Total items: " + totalRecords);
            System.out.println("   Current page: " + currentPage + "/" + totalPages);
            System.out.println("   Showing: " + (pagedItems != null ? pagedItems.size() : 0) + " items");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

            // Set attributes
            request.setAttribute("receiptEntry", receiptEntry);
            request.setAttribute("items", pagedItems);              // Data trang hiện tại
            request.setAttribute("allItems", allItems);             // Toàn bộ data (cho stats nếu cần)
            request.setAttribute("itemCount", totalRecords);        // Tổng số nguyên liệu
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("pageSize", PAGE_SIZE);
            request.setAttribute("totalRecords", totalRecords);

            // Forward đến JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("/view/manager/ViewDetailEntry.jsp");
            dispatcher.forward(request, response);

        } catch (NumberFormatException e) {
            System.err.println("❌ Invalid receiptId format: " + receiptIdStr);
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "receiptId không hợp lệ");

        } catch (Exception e) {
            System.err.println("❌ Error in ReceiptEntryServlet: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
        }
    }
}

//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.ReceiptEntryDAO;
//import buivan.pttk.dao.ReceiptEntryItemDAO;
//import buivan.pttk.model.ReceiptEntry;
//import buivan.pttk.model.ReceiptEntryItem;
//
//import javax.servlet.*;
//import javax.servlet.http.*;
//import javax.servlet.annotation.WebServlet;
//import java.io.IOException;
//import java.util.List;
//
///**
// * Servlet xem chi tiết phiếu nhập và danh sách nguyên liệu
// */
//@WebServlet("/receipt/detail")
//public class ReceiptEntryServlet extends HttpServlet {
//    private ReceiptEntryDAO receiptEntryDAO;
//    private ReceiptEntryItemDAO receiptEntryItemDAO;
//
//    @Override
//    public void init() {
//        receiptEntryDAO = new ReceiptEntryDAO();
//        receiptEntryItemDAO = new ReceiptEntryItemDAO();
//        System.out.println("✅ ReceiptEntryServlet initialized");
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
//        String receiptIdStr = request.getParameter("receiptId");
//
//        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//        System.out.println("📦 ReceiptEntryServlet");
//        System.out.println("   receiptId: " + receiptIdStr);
//
//        if (receiptIdStr == null || receiptIdStr.trim().isEmpty()) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu receiptId");
//            return;
//        }
//
//        try {
//            int receiptId = Integer.parseInt(receiptIdStr.trim());
//
//            // Lấy thông tin phiếu nhập (đã có Supplier và InventoryStaff từ JOIN)
//            ReceiptEntry receiptEntry = receiptEntryDAO.getEntryDetailById(receiptId);
//
//            if (receiptEntry == null) {
//                System.out.println("⚠️ Không tìm thấy phiếu nhập với ID: " + receiptId);
//                response.sendError(HttpServletResponse.SC_NOT_FOUND,
//                        "Không tìm thấy phiếu nhập với ID: " + receiptId);
//                return;
//            }
//
//            System.out.println("✅ Tìm thấy phiếu: " + receiptEntry.getCode());
//
//            // Lấy danh sách items (đã có Ingredient từ JOIN)
//            List<ReceiptEntryItem> items = receiptEntryItemDAO.getItemsByReceiptEntryId(receiptId);
//
//            System.out.println("📊 Số nguyên liệu: " + (items != null ? items.size() : 0));
//            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//
//            // Set attributes
//            request.setAttribute("receiptEntry", receiptEntry);
//            request.setAttribute("items", items);
//            request.setAttribute("itemCount", items != null ? items.size() : 0);
//
//            // Forward đến JSP
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewDetailEntry.jsp");
//            dispatcher.forward(request, response);
//
//        } catch (NumberFormatException e) {
//            System.err.println("❌ Invalid receiptId format: " + receiptIdStr);
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "receiptId không hợp lệ");
//
//        } catch (Exception e) {
//            System.err.println("❌ Error in ReceiptEntryServlet: " + e.getMessage());
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
//        }
//    }
//}


//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.ReceiptEntryDAO;
//import buivan.pttk.dao.SupplierDAO;
//import buivan.pttk.model.ReceiptEntry;
//import buivan.pttk.model.ReceiptEntryItem;
//import buivan.pttk.model.Supplier;
//
//import javax.servlet.*;
//import javax.servlet.http.*;
//import javax.servlet.annotation.WebServlet;
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/receipt/detail")
//public class ReceiptEntryServlet extends HttpServlet {
//    private ReceiptEntryDAO receiptEntryDAO;
//    private SupplierDAO supplierDAO;
//
//    @Override
//    public void init() {
//        receiptEntryDAO = new ReceiptEntryDAO();
//        supplierDAO = new SupplierDAO();
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // Lấy receiptId từ parameter
//        String receiptIdStr = request.getParameter("receiptId");
//
//        if (receiptIdStr == null || receiptIdStr.isEmpty()) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thiếu receiptId");
//            return;
//        }
//
//        try {
//            int receiptId = Integer.parseInt(receiptIdStr);
//
//            // Lấy thông tin phiếu nhập
//            ReceiptEntry receiptEntry = receiptEntryDAO.getEntryDetailById(receiptId);
//
//            if (receiptEntry == null) {
//                response.sendError(HttpServletResponse.SC_NOT_FOUND,
//                        "Không tìm thấy phiếu nhập với ID: " + receiptId);
//                return;
//            }
//
//            // Lấy danh sách nguyên liệu trong phiếu nhập
//            List<ReceiptEntryItem> ingredientList = receiptEntryDAO.getEntryItems(receiptId);
//
//            // Lấy thông tin supplier
//            Supplier supplier = supplierDAO.getSupplierById(receiptEntry.getSupplierId());
//
//            // Set attributes
//            request.setAttribute("receiptEntry", receiptEntry);
//            request.setAttribute("ingredientList", ingredientList);
//            request.setAttribute("supplier", supplier);
//
//            // Forward đến JSP
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewDetailEntry.jsp");
//            dispatcher.forward(request, response);
//
//        } catch (NumberFormatException e) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "receiptId không hợp lệ");
//        }
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        doGet(request, response);
//    }
//}
