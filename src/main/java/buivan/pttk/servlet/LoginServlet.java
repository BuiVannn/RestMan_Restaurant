package buivan.pttk.servlet;

import buivan.pttk.dao.UserDAO;
import buivan.pttk.model.User;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        try {
            this.userDAO = new UserDAO();
            System.out.println("✅ LoginServlet initialized successfully");
        } catch (Exception e) {
            System.err.println("❌ Failed to initialize LoginServlet: " + e.getMessage());
            throw new ServletException("Cannot initialize UserDAO", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Lấy parameters
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🔐 Login attempt - username: " + username + ", role: " + role);

        // Validate input
        if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {

            handleLoginError(request, response, role,
                    "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
            return;
        }

        try {
            // Xác thực người dùng
            User user = userDAO.authenticate(username.trim(), password);

            if (user == null) {
                System.out.println("❌ Authentication failed for user: " + username);
                handleLoginError(request, response, role,
                        "Tên đăng nhập hoặc mật khẩu không đúng!");
                return;
            }

            // ✅ SỬA: So sánh role không phân biệt hoa thường
            if (!isAuthorizedRole(user.getRole(), role)) {
                System.out.println("❌ Role mismatch - User role: " + user.getRole() +
                        ", Required role: " + role);
                handleLoginError(request, response, role,
                        "Bạn không có quyền truy cập với vai trò này!");
                return;
            }

            // Đăng nhập thành công - Tạo session
            createUserSession(request, user);

            System.out.println("✅ Login successful - user: " + user.getUsername() +
                    ", role: " + user.getRole());
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

            // Redirect theo role
            redirectByRole(request, response, user.getRole());

        } catch (Exception e) {
            System.err.println("❌ Login error: " + e.getMessage());
            e.printStackTrace();
            handleLoginError(request, response, role,
                    "Đã xảy ra lỗi trong quá trình đăng nhập!");
        }
    }

    /**
     * ✅ SỬA: Kiểm tra role không phân biệt hoa thường
     */
    private boolean isAuthorizedRole(String userRole, String requestedRole) {
        if (requestedRole == null || requestedRole.isEmpty()) {
            return true;
        }

        // Normalize: chuyển về lowercase để so sánh
        String normalizedUserRole = userRole.toLowerCase();
        String normalizedRequestedRole = requestedRole.toLowerCase();

        return normalizedUserRole.equals(normalizedRequestedRole);
    }

    /**
     * Tạo session cho user
     */
    private void createUserSession(HttpServletRequest request, User user) {
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate();
        }

        HttpSession session = request.getSession(true);
        session.setAttribute("user", user);
        session.setAttribute("userId", user.getId());
        session.setAttribute("username", user.getUsername());
        session.setAttribute("role", user.getRole());
        session.setMaxInactiveInterval(15 * 60);
    }

    /**
     * ✅ SỬA: Redirect theo role (không phân biệt hoa thường)
     */
    private void redirectByRole(HttpServletRequest request, HttpServletResponse response,
                                String role) throws IOException {

        String contextPath = request.getContextPath();
        String normalizedRole = role.toLowerCase();

        if ("manager".equals(normalizedRole)) {
            response.sendRedirect(contextPath + "/view/manager/ViewMainManager.jsp");
        } else if ("customer".equals(normalizedRole)) {
            response.sendRedirect(contextPath + "/view/customer/ViewMainCustomer.jsp");
        } else {
            response.sendRedirect(contextPath + "/dashboard.jsp");
        }
    }

    /**
     * Xử lý lỗi đăng nhập
     */
    private void handleLoginError(HttpServletRequest request, HttpServletResponse response,
                                  String role, String errorMessage)
            throws ServletException, IOException {

        request.setAttribute("errorMessage", errorMessage);

        String loginPage = "/view/user/Login.jsp";
        if (role != null && !role.isEmpty()) {
            loginPage += "?role=" + role;
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher(loginPage);
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            String role = (String) session.getAttribute("role");
            redirectByRole(request, response, role);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/view/user/Login.jsp");
    }

    @Override
    public void destroy() {
        System.out.println("🔴 LoginServlet destroyed");
        super.destroy();
    }
}

//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.UserDAO;
//import buivan.pttk.model.User;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//
///**
// * Servlet xử lý đăng nhập
// * Hỗ trợ role: Manager, Customer
// */
//@WebServlet("/login")
//public class LoginServlet extends HttpServlet {
//    private UserDAO userDAO;
//
//    @Override
//    public void init() throws ServletException {
//        super.init();
//        try {
//            this.userDAO = new UserDAO();
//            System.out.println("✅ LoginServlet initialized successfully");
//        } catch (Exception e) {
//            System.err.println("❌ Failed to initialize LoginServlet: " + e.getMessage());
//            throw new ServletException("Cannot initialize UserDAO", e);
//        }
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // Set encoding
//        request.setCharacterEncoding("UTF-8");
//        response.setCharacterEncoding("UTF-8");
//
//        // Lấy parameters
//        String username = request.getParameter("username");
//        String password = request.getParameter("password");
//        String role = request.getParameter("role");
//
//        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//        System.out.println("🔐 Login attempt - username: " + username + ", role: " + role);
//
//        // Validate input
//        if (username == null || username.trim().isEmpty() ||
//                password == null || password.trim().isEmpty()) {
//
//            handleLoginError(request, response, role,
//                    "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
//            return;
//        }
//
//        try {
//            // Xác thực người dùng
//            User user = userDAO.authenticate(username.trim(), password);
//
//            if (user == null) {
//                System.out.println("❌ Authentication failed for user: " + username);
//                handleLoginError(request, response, role,
//                        "Tên đăng nhập hoặc mật khẩu không đúng!");
//                return;
//            }
//
//            // Kiểm tra role authorization
//            if (!isAuthorizedRole(user.getRole(), role)) {
//                System.out.println("❌ Role mismatch - User role: " + user.getRole() +
//                        ", Required role: " + role);
//                handleLoginError(request, response, role,
//                        "Bạn không có quyền truy cập với vai trò này!");
//                return;
//            }
//
//            // Đăng nhập thành công - Tạo session mới (prevent session fixation)
//            createUserSession(request, user);
//
//            System.out.println("✅ Login successful - user: " + user.getUsername() +
//                    ", role: " + user.getRole());
//            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
//
//            // Redirect theo role
//            redirectByRole(request, response, user.getRole());
//
//        } catch (Exception e) {
//            System.err.println("❌ Login error: " + e.getMessage());
//            e.printStackTrace();
//            handleLoginError(request, response, role,
//                    "Đã xảy ra lỗi trong quá trình đăng nhập. Vui lòng thử lại!");
//        }
//    }
//
//    /**
//     * Kiểm tra authorization theo role
//     */
//    private boolean isAuthorizedRole(String userRole, String requestedRole) {
//        if (requestedRole == null || requestedRole.isEmpty()) {
//            return true; // Không yêu cầu role cụ thể
//        }
//
//        // Normalize role names
//        if ("manager".equalsIgnoreCase(requestedRole)) {
//            return "Manager".equals(userRole);
//        }
//
//        if ("customer".equalsIgnoreCase(requestedRole)) {
//            return "Customer".equals(userRole);
//        }
//
//        // Cho phép các role khác
//        return true;
//    }
//
//    /**
//     * Tạo session mới cho user (prevent session fixation attack)
//     */
//    private void createUserSession(HttpServletRequest request, User user) {
//        // Invalidate old session (security best practice)
//        HttpSession oldSession = request.getSession(false);
//        if (oldSession != null) {
//            oldSession.invalidate();
//        }
//
//        // Create new session
//        HttpSession session = request.getSession(true);
//        session.setAttribute("user", user);
//        session.setAttribute("userId", user.getId());
//        session.setAttribute("username", user.getUsername());
//        session.setAttribute("role", user.getRole());
//
//        // Set session timeout (15 minutes)
//        session.setMaxInactiveInterval(15 * 60);
//    }
//
//    /**
//     * Redirect user theo role
//     */
//    private void redirectByRole(HttpServletRequest request, HttpServletResponse response,
//                                String role) throws IOException {
//
//        String contextPath = request.getContextPath();
//
//        if ("Manager".equals(role)) {
//            response.sendRedirect(contextPath + "/ViewMainManager.jsp");
//        } else if ("Customer".equals(role)) {
//            response.sendRedirect(contextPath + "/ViewMainCustomer.jsp");
//        } else {
//            // Các role khác (SalesStaff, InventoryStaff...)
//            response.sendRedirect(contextPath + "/dashboard.jsp");
//        }
//    }
//
//    /**
//     * Xử lý lỗi đăng nhập
//     */
//    private void handleLoginError(HttpServletRequest request, HttpServletResponse response,
//                                  String role, String errorMessage)
//            throws ServletException, IOException {
//
//        request.setAttribute("errorMessage", errorMessage);
//
//        String loginPage = "/Login.jsp";
//        if (role != null && !role.isEmpty()) {
//            loginPage += "?role=" + role;
//        }
//
//        RequestDispatcher dispatcher = request.getRequestDispatcher(loginPage);
//        dispatcher.forward(request, response);
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        // Nếu đã login, redirect về trang chủ tương ứng
//        HttpSession session = request.getSession(false);
//        if (session != null && session.getAttribute("user") != null) {
//            String role = (String) session.getAttribute("role");
//            redirectByRole(request, response, role);
//            return;
//        }
//
//        // Chưa login, redirect đến trang login
//        response.sendRedirect(request.getContextPath() + "/Login.jsp");
//    }
//
//    @Override
//    public void destroy() {
//        System.out.println("🔴 LoginServlet destroyed");
//        super.destroy();
//    }
//}



//package buivan.pttk.servlet;
//
//import buivan.pttk.dao.UserDAO;
//import buivan.pttk.model.User;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//import java.io.IOException;
//
//@WebServlet("/login")
//public class LoginServlet extends HttpServlet {
//    private UserDAO userDAO;
//
//    @Override
//    public void init() {
//        userDAO = new UserDAO();
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String username = request.getParameter("username");
//        String password = request.getParameter("password");
//        String role = request.getParameter("role");
//
//        System.out.println("Login attempt - username: " + username + ", role: " + role);
//
//        // Xác thực người dùng
//        User user = userDAO.authenticate(username, password);
//
//        if (user == null) {
//            // Đăng nhập thất bại
//            request.setAttribute("errorMessage", "Tên đăng nhập hoặc mật khẩu không đúng!");
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/Login.jsp?role=" + role);
//            dispatcher.forward(request, response);
//            return;
//        }
//
//        // Kiểm tra role
//        if ("manager".equals(role) && !"Manager".equals(user.getRole())) {
//            request.setAttribute("errorMessage", "Bạn không có quyền quản lý!");
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/Login.jsp?role=manager");
//            dispatcher.forward(request, response);
//            return;
//        }
//
//        if ("customer".equals(role) && !"Customer".equals(user.getRole())) {
//            request.setAttribute("errorMessage", "Tài khoản không phải khách hàng!");
//            RequestDispatcher dispatcher = request.getRequestDispatcher("/Login.jsp?role=customer");
//            dispatcher.forward(request, response);
//            return;
//        }
//
//        // Đăng nhập thành công - Lưu session
//        HttpSession session = request.getSession();
//        session.setAttribute("user", user);
//        session.setAttribute("userId", user.getId());
//        session.setAttribute("username", user.getUsername());
//        session.setAttribute("role", user.getRole());
//
//        System.out.println("Login successful - user: " + user.getUsername() + ", role: " + user.getRole());
//
//        // Chuyển hướng theo role
//        if ("Manager".equals(user.getRole())) {
//            response.sendRedirect(request.getContextPath() + "/ViewMainManager.jsp");
//        } else if ("Customer".equals(user.getRole())) {
//            response.sendRedirect(request.getContextPath() + "/ViewMainCustomer.jsp");
//        } else {
//            // Các role khác (SalesStaff, InventoryStaff...)
//            response.sendRedirect(request.getContextPath() + "/dashboard.jsp");
//        }
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//        // Nếu truy cập GET /login, chuyển về trang login
//        response.sendRedirect(request.getContextPath() + "/Login.jsp");
//    }
//}
