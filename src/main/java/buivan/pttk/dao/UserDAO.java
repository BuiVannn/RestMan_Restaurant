package buivan.pttk.dao;

import buivan.pttk.model.User;
import java.sql.*;

public class UserDAO {

    /**
     * Xác thực người dùng (Đăng nhập)
     * WARNING: Password nên được hash (BCrypt/Argon2) trong production
     *
     * @param username Tên đăng nhập
     * @param password Mật khẩu (plain text - chỉ dùng cho demo)
     * @return User object nếu đúng, null nếu sai
     */
    public User authenticate(String username, String password) {
        User user = null;
        String query = "SELECT * FROM tbl_user WHERE username = ? AND password = ?";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = new User();
                    user.setId(rs.getInt("id"));
                    user.setFullName(rs.getString("full_name"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    user.setPhone(rs.getString("phone"));

                    System.out.println("✅ Authentication successful: " + user.getUsername() +
                            " (Role: " + user.getRole() + ")");
                } else {
                    System.out.println("❌ Authentication failed for username: " + username);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error in authenticate: " + e.getMessage());
            e.printStackTrace();
        }

        return user;
    }

    /**
     * Đăng ký User mới (Chỉ cho Customer)
     *
     * @param user Thông tin user cần đăng ký
     * @return true nếu thành công, false nếu thất bại
     */
    public boolean registerCustomer(User user) {
        String queryUser = "INSERT INTO tbl_user (full_name, username, password, email, role, phone) " +
                "VALUES (?, ?, ?, ?, 'Customer', ?)";
        String queryCustomer = "INSERT INTO tbl_customer (user_id) VALUES (?)";

        Connection conn = null;
        PreparedStatement pstmtUser = null;
        PreparedStatement pstmtCustomer = null;

        try {
            conn = DAO.getConnection();
            conn.setAutoCommit(false); // Bắt đầu transaction

            // 1. Insert vào bảng tbl_user
            pstmtUser = conn.prepareStatement(queryUser, Statement.RETURN_GENERATED_KEYS);
            pstmtUser.setString(1, user.getFullName());
            pstmtUser.setString(2, user.getUsername());
            pstmtUser.setString(3, user.getPassword()); // TODO: Hash password in production
            pstmtUser.setString(4, user.getEmail());
            pstmtUser.setString(5, user.getPhone());

            int affectedRows = pstmtUser.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating user failed, no rows affected.");
            }

            // Lấy ID vừa tạo
            int userId;
            try (ResultSet generatedKeys = pstmtUser.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    userId = generatedKeys.getInt(1);
                    user.setId(userId);
                } else {
                    throw new SQLException("Creating user failed, no ID obtained.");
                }
            }

            // 2. Insert vào bảng tbl_customer
            pstmtCustomer = conn.prepareStatement(queryCustomer);
            pstmtCustomer.setInt(1, userId);
            pstmtCustomer.executeUpdate();

            conn.commit(); // Commit transaction
            System.out.println("✅ Customer registered successfully: " + user.getUsername());
            return true;

        } catch (SQLException e) {
            System.err.println("❌ Error in registerCustomer: " + e.getMessage());
            e.printStackTrace();

            // Rollback nếu có lỗi
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("⚠️ Transaction rolled back");
                } catch (SQLException ex) {
                    System.err.println("❌ Rollback failed: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
            return false;

        } finally {
            // Đóng resources
            try {
                if (pstmtCustomer != null) pstmtCustomer.close();
                if (pstmtUser != null) pstmtUser.close();
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("❌ Error closing resources: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Kiểm tra username đã tồn tại chưa
     *
     * @param username Tên đăng nhập cần kiểm tra
     * @return true nếu đã tồn tại, false nếu chưa
     */
    public boolean isUsernameExists(String username) {
        String query = "SELECT COUNT(*) FROM tbl_user WHERE username = ?";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, username);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error in isUsernameExists: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    /**
     * Lấy User theo ID
     *
     * @param userId ID của user
     * @return User object hoặc null
     */
    public User getUserById(int userId) {
        User user = null;
        String query = "SELECT * FROM tbl_user WHERE id = ?";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user = new User();
                    user.setId(rs.getInt("id"));
                    user.setFullName(rs.getString("full_name"));
                    user.setUsername(rs.getString("username"));
                    user.setPassword(rs.getString("password"));
                    user.setEmail(rs.getString("email"));
                    user.setRole(rs.getString("role"));
                    user.setPhone(rs.getString("phone"));
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error in getUserById: " + e.getMessage());
            e.printStackTrace();
        }

        return user;
    }
}


//package buivan.pttk.dao;
//
//import buivan.pttk.model.User;
//import java.sql.*;
//
//public class UserDAO {
//
//    /**
//     * Xác thực người dùng (Đăng nhập)
//     * @param username Tên đăng nhập
//     * @param password Mật khẩu
//     * @return User object nếu đúng, null nếu sai
//     */
//    public User authenticate(String username, String password) {
//        User user = null;
//        String query = "SELECT * FROM User WHERE username = ? AND password = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setString(1, username);
//            pstmt.setString(2, password);
//
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                user = new User();
//                user.setId(rs.getInt("id"));
//                user.setFullName(rs.getString("fullName"));
//                user.setUsername(rs.getString("username"));
//                user.setPassword(rs.getString("password"));
//                user.setEmail(rs.getString("email"));
//                user.setRole(rs.getString("role"));
//                user.setPhone(rs.getString("phone"));
//
//                System.out.println("Authentication successful: " + user.getUsername() + " (Role: " + user.getRole() + ")");
//            } else {
//                System.out.println("Authentication failed for username: " + username);
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Error in authenticate: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return user;
//    }
//
//    /**
//     * Đăng ký User mới (Chỉ cho Customer)
//     * @param user Thông tin user cần đăng ký
//     * @return true nếu thành công, false nếu thất bại
//     */
//    public boolean registerCustomer(User user) {
//        String queryUser = "INSERT INTO User (fullName, username, password, email, role, phone) VALUES (?, ?, ?, ?, 'Customer', ?)";
//        String queryCustomer = "INSERT INTO Customer (UserId) VALUES (?)";
//
//        Connection conn = null;
//        try {
//            conn = DAO.getConnection();
//            conn.setAutoCommit(false); // Bắt đầu transaction
//
//            // 1. Insert vào bảng User
//            int userId;
//            try (PreparedStatement pstmt = conn.prepareStatement(queryUser, Statement.RETURN_GENERATED_KEYS)) {
//                pstmt.setString(1, user.getFullName());
//                pstmt.setString(2, user.getUsername());
//                pstmt.setString(3, user.getPassword());
//                pstmt.setString(4, user.getEmail());
//                pstmt.setString(5, user.getPhone());
//
//                int affectedRows = pstmt.executeUpdate();
//
//                if (affectedRows == 0) {
//                    conn.rollback();
//                    return false;
//                }
//
//                // Lấy ID vừa tạo
//                ResultSet rs = pstmt.getGeneratedKeys();
//                if (rs.next()) {
//                    userId = rs.getInt(1);
//                    user.setId(userId);
//                } else {
//                    conn.rollback();
//                    return false;
//                }
//            }
//
//            // 2. Insert vào bảng Customer
//            try (PreparedStatement pstmtCustomer = conn.prepareStatement(queryCustomer)) {
//                pstmtCustomer.setInt(1, userId);
//                pstmtCustomer.executeUpdate();
//            }
//
//            conn.commit(); // Commit transaction
//            System.out.println("Customer registered successfully: " + user.getUsername());
//            return true;
//
//        } catch (SQLException e) {
//            System.err.println("Error in registerCustomer: " + e.getMessage());
//            e.printStackTrace();
//
//            // Rollback nếu có lỗi
//            if (conn != null) {
//                try {
//                    conn.rollback();
//                } catch (SQLException ex) {
//                    ex.printStackTrace();
//                }
//            }
//            return false;
//
//        } finally {
//            if (conn != null) {
//                try {
//                    conn.setAutoCommit(true);
//                    conn.close();
//                } catch (SQLException e) {
//                    e.printStackTrace();
//                }
//            }
//        }
//    }
//
//    /**
//     * Kiểm tra username đã tồn tại chưa
//     * @param username Tên đăng nhập cần kiểm tra
//     * @return true nếu đã tồn tại, false nếu chưa
//     */
//    public boolean isUsernameExists(String username) {
//        String query = "SELECT COUNT(*) FROM User WHERE username = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setString(1, username);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                return rs.getInt(1) > 0;
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Error in isUsernameExists: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return false;
//    }
//}
