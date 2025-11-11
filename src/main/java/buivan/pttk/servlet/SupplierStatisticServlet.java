package buivan.pttk.servlet;

import buivan.pttk.dao.SupplierDAO;
import buivan.pttk.model.SupplierStatistic;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Servlet xử lý thống kê nhà cung cấp theo số lượng hàng nhập
 */
@WebServlet("/supplier/statistic")
public class SupplierStatisticServlet extends HttpServlet {
    private SupplierDAO supplierDAO;
    private static final int PAGE_SIZE = 5; // Số record mỗi trang

    @Override
    public void init() {
        supplierDAO = new SupplierDAO();
        System.out.println("✅ SupplierStatisticServlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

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

        // Format HTML5 date input: yyyy-MM-dd
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
        // Format hiển thị: dd/MM/yyyy
        SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");

        Date startDate;
        Date endDate;
        String startDateDisplay;
        String endDateDisplay;
        String errorMessage = null;

        try {
            if (startDateStr != null && endDateStr != null &&
                    !startDateStr.trim().isEmpty() && !endDateStr.trim().isEmpty()) {

                // Parse từ HTML input (yyyy-MM-dd)
                Date parsedStartDate = inputFormat.parse(startDateStr);
                Date parsedEndDate = inputFormat.parse(endDateStr);

                // Validation: Kiểm tra startDate <= endDate
                if (parsedStartDate.after(parsedEndDate)) {
                    errorMessage = "Ngày bắt đầu không thể lớn hơn ngày kết thúc!";

                    // Hoán đổi để hiển thị đúng
                    Date temp = parsedStartDate;
                    parsedStartDate = parsedEndDate;
                    parsedEndDate = temp;

                    // Swap string values
                    String tempStr = startDateStr;
                    startDateStr = endDateStr;
                    endDateStr = tempStr;
                }

                startDate = parsedStartDate;
                endDate = parsedEndDate;

                // Format để hiển thị (dd/MM/yyyy)
                startDateDisplay = displayFormat.format(parsedStartDate);
                endDateDisplay = displayFormat.format(parsedEndDate);

            } else {
                // Mặc định: từ đầu tháng đến hiện tại
                Calendar cal = Calendar.getInstance();
                cal.set(Calendar.DAY_OF_MONTH, 1);
                cal.set(Calendar.HOUR_OF_DAY, 0);
                cal.set(Calendar.MINUTE, 0);
                cal.set(Calendar.SECOND, 0);

                startDate = cal.getTime();
                endDate = new Date();

                // Format cả hai loại
                startDateStr = inputFormat.format(startDate);
                endDateStr = inputFormat.format(endDate);
                startDateDisplay = displayFormat.format(startDate);
                endDateDisplay = displayFormat.format(endDate);
            }

            // Lấy TOÀN BỘ thống kê từ DAO
            List<SupplierStatistic> allStatistics = supplierDAO.getStatisticsByPeriod(startDate, endDate);

            // Tính toán phân trang
            int totalRecords = allStatistics.size();
            int totalPages = (int) Math.ceil((double) totalRecords / PAGE_SIZE);

            // Đảm bảo currentPage không vượt quá totalPages
            if (currentPage > totalPages && totalPages > 0) {
                currentPage = totalPages;
            }

            // Lấy data cho trang hiện tại
            int fromIndex = (currentPage - 1) * PAGE_SIZE;
            int toIndex = Math.min(fromIndex + PAGE_SIZE, totalRecords);

            List<SupplierStatistic> pagedStatistics =
                    (totalRecords > 0) ? allStatistics.subList(fromIndex, toIndex) : allStatistics;

            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println("📊 Supplier Statistics");
            System.out.println("   Total records: " + totalRecords);
            System.out.println("   Current page: " + currentPage + "/" + totalPages);
            System.out.println("   Page size: " + PAGE_SIZE);
            System.out.println("   From index: " + fromIndex + " to " + toIndex);
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

            // Set attributes
            request.setAttribute("statistics", pagedStatistics);        // Data trang hiện tại
            request.setAttribute("allStatistics", allStatistics);       // Toàn bộ data (cho stats)
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("pageSize", PAGE_SIZE);
            request.setAttribute("totalRecords", totalRecords);
            request.setAttribute("startDate", startDateStr);
            request.setAttribute("endDate", endDateStr);
            request.setAttribute("startDateDisplay", startDateDisplay);
            request.setAttribute("endDateDisplay", endDateDisplay);
            request.setAttribute("errorMessage", errorMessage);

            // Forward đến JSP
            RequestDispatcher dispatcher = request.getRequestDispatcher("/view/manager/ViewSupplierStatistic.jsp");
            dispatcher.forward(request, response);

        } catch (ParseException e) {
            System.err.println("❌ Parse date error: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Định dạng ngày không hợp lệ");

        } catch (Exception e) {
            System.err.println("❌ Server error: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
        }
    }
}

//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.SupplierDAO;
//import buivan.pttk.model.SupplierStatistic;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.Calendar;
//import java.util.Date;
//import java.util.List;
//
///**
// * Servlet xử lý thống kê nhà cung cấp theo số lượng hàng nhập
// */
//@WebServlet("/supplier/statistic")
//public class SupplierStatisticServlet extends HttpServlet {
//    private SupplierDAO supplierDAO;
//
//    @Override
//    public void init() {
//        supplierDAO = new SupplierDAO();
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
//        String startDateStr = request.getParameter("startDate");
//        String endDateStr = request.getParameter("endDate");
//
//        // Format HTML5 date input: yyyy-MM-dd
//        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
//        // Format hiển thị: dd/MM/yyyy
//        SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");
//
//        Date startDate;
//        Date endDate;
//        String startDateDisplay;
//        String endDateDisplay;
//        String errorMessage = null;
//
//        try {
//            if (startDateStr != null && endDateStr != null &&
//                    !startDateStr.trim().isEmpty() && !endDateStr.trim().isEmpty()) {
//
//                // Parse từ HTML input (yyyy-MM-dd)
//                Date parsedStartDate = inputFormat.parse(startDateStr);
//                Date parsedEndDate = inputFormat.parse(endDateStr);
//
//                // Validation: Kiểm tra startDate <= endDate
//                if (parsedStartDate.after(parsedEndDate)) {
//                    errorMessage = "Ngày bắt đầu không thể lớn hơn ngày kết thúc!";
//
//                    // Hoán đổi để hiển thị đúng
//                    Date temp = parsedStartDate;
//                    parsedStartDate = parsedEndDate;
//                    parsedEndDate = temp;
//
//                    // Swap string values
//                    String tempStr = startDateStr;
//                    startDateStr = endDateStr;
//                    endDateStr = tempStr;
//                }
//
//                startDate = parsedStartDate;
//                endDate = parsedEndDate;
//
//                // Format để hiển thị (dd/MM/yyyy)
//                startDateDisplay = displayFormat.format(parsedStartDate);
//                endDateDisplay = displayFormat.format(parsedEndDate);
//
//            } else {
//                // Mặc định: từ đầu tháng đến hiện tại
//                Calendar cal = Calendar.getInstance();
//                cal.set(Calendar.DAY_OF_MONTH, 1);
//                cal.set(Calendar.HOUR_OF_DAY, 0);
//                cal.set(Calendar.MINUTE, 0);
//                cal.set(Calendar.SECOND, 0);
//
//                startDate = cal.getTime();
//                endDate = new Date();
//
//                // Format cả hai loại
//                startDateStr = inputFormat.format(startDate);
//                endDateStr = inputFormat.format(endDate);
//                startDateDisplay = displayFormat.format(startDate);
//                endDateDisplay = displayFormat.format(endDate);
//            }
//
//            // Lấy thống kê từ DAO
//            List<SupplierStatistic> statistics = supplierDAO.getStatisticsByPeriod(startDate, endDate);
//
//            // Set attributes
//            request.setAttribute("statistics", statistics);
//            request.setAttribute("startDate", startDateStr);
//            request.setAttribute("endDate", endDateStr);
//            request.setAttribute("startDateDisplay", startDateDisplay);
//            request.setAttribute("endDateDisplay", endDateDisplay);
//            request.setAttribute("errorMessage", errorMessage);
//
//            // Forward đến JSP
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewSupplierStatistic.jsp");
//            dispatcher.forward(request, response);
//
//        } catch (ParseException e) {
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Định dạng ngày không hợp lệ");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
//        }
//    }
//}
//


// cũ

//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.SupplierDAO;
//import buivan.pttk.model.SupplierStatistic;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.util.Calendar;
//import java.util.List;
//
//@WebServlet("/supplier/statistic")
//public class SupplierStatisticServlet extends HttpServlet {
//    private SupplierDAO supplierDAO;
//
//    @Override
//    public void init() {
//        supplierDAO = new SupplierDAO();
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse res)
//            throws ServletException, IOException {
//
//        String startDateStr = req.getParameter("startDate");
//        String endDateStr = req.getParameter("endDate");
//
//        // Format HTML5 date input: yyyy-MM-dd
//        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
//        // Format hiển thị: dd/MM/yyyy
//        SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");
//
//        java.sql.Date startDate;
//        java.sql.Date endDate;
//        String startDateDisplay;
//        String endDateDisplay;
//        String errorMessage = null;
//
//        try {
//            if (startDateStr != null && endDateStr != null &&
//                    !startDateStr.isEmpty() && !endDateStr.isEmpty()) {
//
//                // Parse từ HTML input (yyyy-MM-dd)
//                java.util.Date parsedStartDate = inputFormat.parse(startDateStr);
//                java.util.Date parsedEndDate = inputFormat.parse(endDateStr);
//
//                // Validation: Kiểm tra startDate <= endDate
//                if (parsedStartDate.after(parsedEndDate)) {
//                    errorMessage = "Ngày bắt đầu không thể lớn hơn ngày kết thúc!";
//
//                    // Hoán đổi để hiển thị đúng
//                    java.util.Date temp = parsedStartDate;
//                    parsedStartDate = parsedEndDate;
//                    parsedEndDate = temp;
//
//                    // Swap string values
//                    String tempStr = startDateStr;
//                    startDateStr = endDateStr;
//                    endDateStr = tempStr;
//                }
//
//                startDate = new java.sql.Date(parsedStartDate.getTime());
//                endDate = new java.sql.Date(parsedEndDate.getTime());
//
//                // Format để hiển thị (dd/MM/yyyy)
//                startDateDisplay = displayFormat.format(parsedStartDate);
//                endDateDisplay = displayFormat.format(parsedEndDate);
//
//            } else {
//                // Mặc định: từ đầu tháng đến hiện tại
//                Calendar cal = Calendar.getInstance();
//                cal.set(Calendar.DAY_OF_MONTH, 1);
//                cal.set(Calendar.HOUR_OF_DAY, 0);
//                cal.set(Calendar.MINUTE, 0);
//                cal.set(Calendar.SECOND, 0);
//
//                java.util.Date utilStartDate = cal.getTime();
//                java.util.Date utilEndDate = new java.util.Date();
//
//                startDate = new java.sql.Date(utilStartDate.getTime());
//                endDate = new java.sql.Date(utilEndDate.getTime());
//
//                // Format cả hai loại
//                startDateStr = inputFormat.format(utilStartDate);
//                endDateStr = inputFormat.format(utilEndDate);
//                startDateDisplay = displayFormat.format(utilStartDate);
//                endDateDisplay = displayFormat.format(utilEndDate);
//            }
//
//            // Lấy thống kê từ DAO
//            List<SupplierStatistic> statistics = supplierDAO.getStatisticByPeriod(startDate, endDate);
//
//            // Set attributes
//            req.setAttribute("statistics", statistics);
//            req.setAttribute("startDate", startDateStr);
//            req.setAttribute("endDate", endDateStr);
//            req.setAttribute("startDateDisplay", startDateDisplay);
//            req.setAttribute("endDateDisplay", endDateDisplay);
//            req.setAttribute("errorMessage", errorMessage);  // Thêm error message
//
//            // Forward đến JSP
//            RequestDispatcher dispatcher = req.getRequestDispatcher("/ViewSupplierStatistic.jsp");
//            dispatcher.forward(req, res);
//
//        } catch (ParseException e) {
//            e.printStackTrace();
//            System.err.println("Lỗi chuyển đổi định dạng ngày: " + e.getMessage());
//            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Định dạng ngày không hợp lệ");
//        } catch (Exception e) {
//            e.printStackTrace();
//            System.err.println("Lỗi không mong muốn: " + e.getMessage());
//            res.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Lỗi server");
//        }
//    }
//
////    @Override
////    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
////            throws ServletException, IOException {
////        doGet(req, resp);
////    }
//}
