package buivan.pttk.servlet;

import buivan.pttk.dao.DishDAO;
import buivan.pttk.model.Dish;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/dishes")
public class DishServlet extends HttpServlet {
    private DishDAO dishDAO;
    private static final int PAGE_SIZE = 5; // Số món ăn mỗi trang

    @Override
    public void init() {
        System.out.println("✅ DishServlet initialized");
        dishDAO = new DishDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set encoding để hỗ trợ tiếng Việt
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String dishIdStr = request.getParameter("dishId");
        String dishName = request.getParameter("dishName");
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
        System.out.println("📥 DishServlet doGet");
        System.out.println("   action: " + action);
        System.out.println("   dishId: " + dishIdStr);
        System.out.println("   dishName: " + dishName);
        System.out.println("   page: " + currentPage);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        try {
            if ("detail".equals(action) && dishIdStr != null) {
                viewDishDetail(request, response, dishIdStr);
            } else if (dishName != null && !dishName.trim().isEmpty()) {
                searchDishes(request, response, dishName, currentPage);
            } else {
                listAllDishes(request, response, currentPage);
            }

        } catch (Exception e) {
            System.err.println("❌ Lỗi trong DishServlet: " + e.getMessage());
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Lỗi xử lý: " + e.getMessage());
        }
    }

    private void viewDishDetail(HttpServletRequest request, HttpServletResponse response,
                                String dishIdStr) throws ServletException, IOException {
        try {
            int dishId = Integer.parseInt(dishIdStr);

            Dish dish = dishDAO.getDetailDish(dishId);

            if (dish == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Không tìm thấy món ăn với ID: " + dishId);
                return;
            }

            request.setAttribute("dish", dish);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/view/customer/ViewDetailDish.jsp");
            dispatcher.forward(request, response);

            System.out.println("✅ Hiển thị chi tiết món: " + dish.getName());

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "ID món ăn không hợp lệ: " + dishIdStr);
        }
    }

    private void searchDishes(HttpServletRequest request, HttpServletResponse response,
                              String dishName, int currentPage) throws ServletException, IOException {

        System.out.println("🔍 Tìm kiếm món với từ khóa: " + dishName);

        // Lấy TOÀN BỘ kết quả tìm kiếm
        List<Dish> allDishes = dishDAO.getListDishSearch(dishName);

        System.out.println("📊 Kết quả: Tìm thấy " + allDishes.size() + " món");

        // Tính toán phân trang
        int totalRecords = allDishes.size();
        int totalPages = (int) Math.ceil((double) totalRecords / PAGE_SIZE);

        if (currentPage > totalPages && totalPages > 0) {
            currentPage = totalPages;
        }

        // Lấy data cho trang hiện tại
        List<Dish> pagedDishes;
        if (totalRecords > 0) {
            int fromIndex = (currentPage - 1) * PAGE_SIZE;
            int toIndex = Math.min(fromIndex + PAGE_SIZE, totalRecords);
            pagedDishes = allDishes.subList(fromIndex, toIndex);
        } else {
            pagedDishes = allDishes;
        }

        // Debug - In ra tên các món
        for (Dish d : pagedDishes) {
            System.out.println("   - " + d.getName() + " (" + d.getPrice() + " VNĐ)");
        }

        System.out.println("📄 Page " + currentPage + "/" + totalPages +
                " (Showing " + pagedDishes.size() + " dishes)");

        request.setAttribute("dishes", pagedDishes);
        request.setAttribute("allDishes", allDishes);
        request.setAttribute("searchKeyword", dishName);
        request.setAttribute("resultCount", totalRecords);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("pageSize", PAGE_SIZE);
        request.setAttribute("totalRecords", totalRecords);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/view/customer/ViewSearchDishes.jsp");
        dispatcher.forward(request, response);
    }

    private void listAllDishes(HttpServletRequest request, HttpServletResponse response,
                               int currentPage) throws ServletException, IOException {

        System.out.println("📋 Lấy tất cả món ăn");

        // Lấy TOÀN BỘ món ăn
        List<Dish> allDishes = dishDAO.getAllDishes();

        System.out.println("📊 Kết quả: " + allDishes.size() + " món");

        // Tính toán phân trang
        int totalRecords = allDishes.size();
        int totalPages = (int) Math.ceil((double) totalRecords / PAGE_SIZE);

        if (currentPage > totalPages && totalPages > 0) {
            currentPage = totalPages;
        }

        // Lấy data cho trang hiện tại
        List<Dish> pagedDishes;
        if (totalRecords > 0) {
            int fromIndex = (currentPage - 1) * PAGE_SIZE;
            int toIndex = Math.min(fromIndex + PAGE_SIZE, totalRecords);
            pagedDishes = allDishes.subList(fromIndex, toIndex);
        } else {
            pagedDishes = allDishes;
        }

        // Debug - In ra 5 món đầu tiên của trang hiện tại
        int count = 0;
        for (Dish d : pagedDishes) {
            if (count++ < 5) {
                System.out.println("   - " + d.getName() + " (" + d.getPrice() + " VNĐ)");
            }
        }
        if (pagedDishes.size() > 5) {
            System.out.println("   ... và " + (pagedDishes.size() - 5) + " món khác trên trang này");
        }

        System.out.println("📄 Page " + currentPage + "/" + totalPages);

        request.setAttribute("dishes", pagedDishes);
        request.setAttribute("allDishes", allDishes);
        request.setAttribute("resultCount", totalRecords);
        request.setAttribute("currentPage", currentPage);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("pageSize", PAGE_SIZE);
        request.setAttribute("totalRecords", totalRecords);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/view/customer/ViewSearchDishes.jsp");
        dispatcher.forward(request, response);
    }
}



//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.DishDAO;
//import buivan.pttk.model.Dish;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/dishes")
//public class DishServlet extends HttpServlet {
//    private DishDAO dishDAO;
//
//    @Override
//    public void init() {
//        System.out.println("✅ DishServlet initialized");
//        dishDAO = new DishDAO();
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // Set encoding để hỗ trợ tiếng Việt
//        request.setCharacterEncoding("UTF-8");
//        response.setCharacterEncoding("UTF-8");
//
//        String action = request.getParameter("action");
//        String dishIdStr = request.getParameter("dishId");
//        String dishName = request.getParameter("dishName");
//
//        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//        System.out.println("📥 DishServlet doGet");
//        System.out.println("   action: " + action);
//        System.out.println("   dishId: " + dishIdStr);
//        System.out.println("   dishName: " + dishName);
//        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//
//        try {
//            if ("detail".equals(action) && dishIdStr != null) {
//                viewDishDetail(request, response, dishIdStr);
//            } else if (dishName != null && !dishName.trim().isEmpty()) {
//                searchDishes(request, response, dishName);
//            } else {
//                listAllDishes(request, response);
//            }
//
//        } catch (Exception e) {
//            System.err.println("❌ Lỗi trong DishServlet: " + e.getMessage());
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
//                    "Lỗi xử lý: " + e.getMessage());
//        }
//    }
//
//    private void viewDishDetail(HttpServletRequest request, HttpServletResponse response,
//                                String dishIdStr) throws ServletException, IOException {
//        try {
//            int dishId = Integer.parseInt(dishIdStr);
//
//            Dish dish = dishDAO.getDetailDish(dishId);
//
//            if (dish == null) {
//                response.sendError(HttpServletResponse.SC_NOT_FOUND,
//                        "Không tìm thấy món ăn với ID: " + dishId);
//                return;
//            }
//
//            request.setAttribute("dish", dish);
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewDetailDish.jsp");
//            dispatcher.forward(request, response);
//
//            System.out.println("✅ Hiển thị chi tiết món: " + dish.getName());
//
//        } catch (NumberFormatException e) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
//                    "ID món ăn không hợp lệ: " + dishIdStr);
//        }
//    }
//
//    private void searchDishes(HttpServletRequest request, HttpServletResponse response,
//                              String dishName) throws ServletException, IOException {
//
//        System.out.println("🔍 Tìm kiếm món với từ khóa: " + dishName);
//
//        List<Dish> dishes = dishDAO.getListDishSearch(dishName);
//
//        System.out.println("📊 Kết quả: Tìm thấy " + dishes.size() + " món");
//
//        // Debug - In ra tên các món tìm được
//        for (Dish d : dishes) {
//            System.out.println("   - " + d.getName() + " (" + d.getPrice() + " VNĐ)");
//        }
//
//        request.setAttribute("dishes", dishes);
//        request.setAttribute("searchKeyword", dishName);
//        request.setAttribute("resultCount", dishes.size());
//
//        RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewSearchDishes.jsp");
//        dispatcher.forward(request, response);
//    }
//
//    private void listAllDishes(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        System.out.println("📋 Lấy tất cả món ăn");
//
//        List<Dish> dishes = dishDAO.getAllDishes();
//
//        System.out.println("📊 Kết quả: " + dishes.size() + " món");
//
//        // Debug - In ra 5 món đầu tiên
//        int count = 0;
//        for (Dish d : dishes) {
//            if (count++ < 5) {
//                System.out.println("   - " + d.getName() + " (" + d.getPrice() + " VNĐ)");
//            }
//        }
//        if (dishes.size() > 5) {
//            System.out.println("   ... và " + (dishes.size() - 5) + " món khác");
//        }
//
//        request.setAttribute("dishes", dishes);
//        request.setAttribute("resultCount", dishes.size());
//
//        RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewSearchDishes.jsp");
//        dispatcher.forward(request, response);
//    }
//}
//










//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.DishDAO;
//import buivan.pttk.model.Dish;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.util.List;
//
//@WebServlet("/dishes")
//public class DishServlet extends HttpServlet {
//    private DishDAO dishDAO;
//
//    @Override
//    public void init() {
//        System.out.println("DishServlet initialized");
//        dishDAO = new DishDAO();
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // Lấy các tham số từ request
//        String action = request.getParameter("action");
//        String dishIdStr = request.getParameter("dishId");
//        String dishName = request.getParameter("dishName");
//
//        System.out.println("DishServlet doGet - action: " + action +
//                ", dishId: " + dishIdStr +
//                ", dishName: " + dishName);
//
//        try {
//            // Xử lý theo action
//            if ("detail".equals(action) && dishIdStr != null) {
//                // Xem chi tiết món
//                viewDishDetail(request, response, dishIdStr);
//            } else if (dishName != null && !dishName.trim().isEmpty()) {
//                // Tìm kiếm món theo tên
//                searchDishes(request, response, dishName);
//            } else {
//                // Hiển thị tất cả món
//                listAllDishes(request, response);
//            }
//
//        } catch (Exception e) {
//            System.err.println("Lỗi trong DishServlet: " + e.getMessage());
//            e.printStackTrace();
//            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
//                    "Lỗi xử lý: " + e.getMessage());
//        }
//    }
//
//    /**
//     * Xem chi tiết món ăn
//     */
//    private void viewDishDetail(HttpServletRequest request, HttpServletResponse response,
//                                String dishIdStr) throws ServletException, IOException {
//        try {
//            int dishId = Integer.parseInt(dishIdStr);
//
//            // Lấy chi tiết món
//            Dish dish = dishDAO.getDetailDish(dishId);
//
//            if (dish == null) {
//                response.sendError(HttpServletResponse.SC_NOT_FOUND,
//                        "Không tìm thấy món ăn với ID: " + dishId);
//                return;
//            }
//
//            // Set attribute và forward đến trang chi tiết
//            request.setAttribute("dish", dish);
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewDishDetail.jsp");
//            dispatcher.forward(request, response);
//
//            System.out.println("Hiển thị chi tiết món: " + dish.getName());
//
//        } catch (NumberFormatException e) {
//            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
//                    "ID món ăn không hợp lệ: " + dishIdStr);
//        }
//    }
//
//    /**
//     * Tìm kiếm món ăn theo tên
//     */
//    private void searchDishes(HttpServletRequest request, HttpServletResponse response,
//                              String dishName) throws ServletException, IOException {
//
//        // Tìm kiếm món ăn
//        List<Dish> dishes = dishDAO.getListDishSearch(dishName);
//
//        System.out.println("Tìm thấy " + dishes.size() + " món với từ khóa: " + dishName);
//
//        // Set attributes
//        request.setAttribute("dishes", dishes);
//        request.setAttribute("searchKeyword", dishName);
//        request.setAttribute("resultCount", dishes.size());
//
//        // Forward đến trang danh sách
//        RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewSearchDishes.jsp");
//        dispatcher.forward(request, response);
//    }
//
//    /**
//     * Hiển thị tất cả món ăn
//     */
//    private void listAllDishes(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // Lấy tất cả món ăn
//        List<Dish> dishes = dishDAO.getAllDishes();
//
//        System.out.println("Hiển thị tất cả " + dishes.size() + " món");
//
//        // Set attributes
//        request.setAttribute("dishes", dishes);
//        request.setAttribute("resultCount", dishes.size());
//
//        // Forward đến trang danh sách
//        RequestDispatcher dispatcher = request.getRequestDispatcher("/ViewSearchDishes.jsp");
//        dispatcher.forward(request, response);
//    }
//}
