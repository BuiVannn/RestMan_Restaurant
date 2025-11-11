package buivan.pttk.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet xử lý đăng xuất
 * Invalidate session và redirect về trang login
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🚪 Logout request");

        // Lấy session hiện tại (không tạo mới)
        HttpSession session = request.getSession(false);

        if (session != null) {
            // Lấy thông tin user trước khi xóa
            String username = (String) session.getAttribute("username");
            String role = (String) session.getAttribute("role");

            System.out.println("   User: " + username);
            System.out.println("   Role: " + role);

            // Invalidate session - xóa tất cả attributes
            session.invalidate();

            System.out.println("✅ Session invalidated successfully");
        } else {
            System.out.println("⚠️ No active session found");
        }

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Redirect về trang login
        response.sendRedirect(request.getContextPath() + "/view/user/Login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // POST cũng xử lý giống GET
        doGet(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("🔴 LogoutServlet destroyed");
        super.destroy();
    }
}
