package buivan.pttk.dao;

import buivan.pttk.model.Dish;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DishDAO {

    /**
     * Tìm kiếm món ăn theo tên (tìm kiếm gần đúng)
     * Ví dụ: Nhập "phở" sẽ tìm thấy "Phở Bò Đặc Biệt"
     */
    public List<Dish> getListDishSearch(String dishName) {
        List<Dish> listDish = new ArrayList<>();
        String query = "SELECT * FROM tbl_dish WHERE name LIKE ? ORDER BY name";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, "%" + dishName + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Dish dish = new Dish();
                    dish.setId(rs.getInt("id"));
                    dish.setName(rs.getString("name"));
                    dish.setPrice(rs.getDouble("price"));
                    dish.setSize(rs.getString("size"));
                    dish.setCategory(rs.getString("category"));
                    dish.setImageUrl(rs.getString("image_url"));
                    dish.setDescription(rs.getString("description"));
                    dish.setStatus(rs.getString("status"));
                    dish.setCreatedAt(rs.getTimestamp("created_at"));
                    dish.setUpdatedAt(rs.getTimestamp("updated_at"));

                    listDish.add(dish);
                }
            }

            System.out.println("Tìm thấy " + listDish.size() + " món với từ khóa: " + dishName);

        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm kiếm món: " + e.getMessage());
            e.printStackTrace();
        }

        return listDish;
    }

    /**
     * Lấy tất cả món ăn
     */
    public List<Dish> getAllDishes() {
        List<Dish> listDish = new ArrayList<>();
        String query = "SELECT * FROM tbl_dish ORDER BY category, name";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Dish dish = new Dish();
                dish.setId(rs.getInt("id"));
                dish.setName(rs.getString("name"));
                dish.setPrice(rs.getDouble("price"));
                dish.setSize(rs.getString("size"));
                dish.setCategory(rs.getString("category"));
                dish.setImageUrl(rs.getString("image_url"));
                dish.setDescription(rs.getString("description"));
                dish.setStatus(rs.getString("status"));
                dish.setCreatedAt(rs.getTimestamp("created_at"));
                dish.setUpdatedAt(rs.getTimestamp("updated_at"));

                listDish.add(dish);
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách món: " + e.getMessage());
            e.printStackTrace();
        }

        return listDish;
    }

    /**
     * Lấy món ăn theo ID
     */
    public Dish getDishById(int dishId) {
        Dish dish = null;
        String query = "SELECT * FROM tbl_dish WHERE id = ?";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, dishId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    dish = new Dish();
                    dish.setId(rs.getInt("id"));
                    dish.setName(rs.getString("name"));
                    dish.setPrice(rs.getDouble("price"));
                    dish.setSize(rs.getString("size"));
                    dish.setCategory(rs.getString("category"));
                    dish.setImageUrl(rs.getString("image_url"));
                    dish.setDescription(rs.getString("description"));
                    dish.setStatus(rs.getString("status"));
                    dish.setCreatedAt(rs.getTimestamp("created_at"));
                    dish.setUpdatedAt(rs.getTimestamp("updated_at"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy món theo ID: " + e.getMessage());
            e.printStackTrace();
        }

        return dish;
    }

    /**
     * Lấy thông tin chi tiết món ăn theo ID
     * Sử dụng cho trang chi tiết món ăn
     */
    public Dish getDetailDish(int dishId) {
        Dish dish = null;

        String query =
                "SELECT " +
                        "    d.id, " +
                        "    d.name, " +
                        "    d.price, " +
                        "    d.size, " +
                        "    d.category, " +
                        "    d.image_url, " +
                        "    d.description, " +
                        "    d.status, " +
                        "    d.created_at, " +
                        "    d.updated_at " +
                        "FROM tbl_dish d " +
                        "WHERE d.id = ?";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            System.out.println("Đang lấy chi tiết món ăn với ID: " + dishId);

            pstmt.setInt(1, dishId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    dish = new Dish();
                    dish.setId(rs.getInt("id"));
                    dish.setName(rs.getString("name"));
                    dish.setPrice(rs.getDouble("price"));
                    dish.setSize(rs.getString("size"));
                    dish.setCategory(rs.getString("category"));
                    dish.setImageUrl(rs.getString("image_url"));
                    dish.setDescription(rs.getString("description"));
                    dish.setStatus(rs.getString("status"));
                    dish.setCreatedAt(rs.getTimestamp("created_at"));
                    dish.setUpdatedAt(rs.getTimestamp("updated_at"));

                    System.out.println("Đã tìm thấy món: " + dish.getName());
                } else {
                    System.out.println("Không tìm thấy món ăn với ID: " + dishId);
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy chi tiết món ăn: " + e.getMessage());
            e.printStackTrace();
        }

        return dish;
    }
}


//package buivan.pttk.dao;
//
//import buivan.pttk.model.Dish;
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class DishDAO {
//
//    /**
//     * Tìm kiếm món ăn theo tên (tìm kiếm gần đúng)
//     * Ví dụ: Nhập "phở" sẽ tìm thấy "Phở Bò Đặc Biệt"
//     */
//    public List<Dish> getListDishSearch(String dishName) {
//        List<Dish> listDish = new ArrayList<>();
//
//        // Sử dụng tên bảng đúng: tbl_dish
//        String query = "SELECT * FROM tbl_dish WHERE name LIKE ? ORDER BY name";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query);
//             ResultSet rs = pstmt.executeQuery()) {
//
//            // Thêm % trước và sau để tìm kiếm bất kỳ vị trí nào trong tên
//            pstmt.setString(1, "%" + dishName + "%");
//
//            while (rs.next()) {
//                Dish dish = new Dish();
//                dish.setId(rs.getInt("id"));
//                dish.setName(rs.getString("name"));
//                dish.setPrice(rs.getDouble("price"));
//                dish.setSize(rs.getString("size"));
//                dish.setCategory(rs.getString("category"));
//                dish.setImageUrl(rs.getString("image_url"));
//                dish.setDescription(rs.getString("description"));
//                dish.setStatus(rs.getString("status"));
//                dish.setCreatedAt(rs.getTimestamp("created_at"));
//                dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//
//                listDish.add(dish);
//            }
//
//            System.out.println("Tìm thấy " + listDish.size() + " món với từ khóa: " + dishName);
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi tìm kiếm món: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return listDish;
//    }
//
//    /**
//     * Lấy tất cả món ăn
//     */
//    public List<Dish> getAllDishes() {
//        List<Dish> listDish = new ArrayList<>();
//        String query = "SELECT * FROM tbl_dish ORDER BY category, name";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query);
//             ResultSet rs = pstmt.executeQuery()) {
//
//            while (rs.next()) {
//                Dish dish = new Dish();
//                dish.setId(rs.getInt("id"));
//                dish.setName(rs.getString("name"));
//                dish.setPrice(rs.getDouble("price"));
//                dish.setSize(rs.getString("size"));
//                dish.setCategory(rs.getString("category"));
//                dish.setImageUrl(rs.getString("image_url"));
//                dish.setDescription(rs.getString("description"));
//                dish.setStatus(rs.getString("status"));
//                dish.setCreatedAt(rs.getTimestamp("created_at"));
//                dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//
//                listDish.add(dish);
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi lấy danh sách món: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return listDish;
//    }
//
//    /**
//     * Lấy món ăn theo ID
//     */
//    public Dish getDishById(int dishId) {
//        Dish dish = null;
//        String query = "SELECT * FROM tbl_dish WHERE id = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setInt(1, dishId);
//
//            try (ResultSet rs = pstmt.executeQuery()) {
//                if (rs.next()) {
//                    dish = new Dish();
//                    dish.setId(rs.getInt("id"));
//                    dish.setName(rs.getString("name"));
//                    dish.setPrice(rs.getDouble("price"));
//                    dish.setSize(rs.getString("size"));
//                    dish.setCategory(rs.getString("category"));
//                    dish.setImageUrl(rs.getString("image_url"));
//                    dish.setDescription(rs.getString("description"));
//                    dish.setStatus(rs.getString("status"));
//                    dish.setCreatedAt(rs.getTimestamp("created_at"));
//                    dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//                }
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi lấy món theo ID: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return dish;
//    }
//
//    /**
//     * Lấy thông tin chi tiết món ăn theo ID
//     * Sử dụng cho trang chi tiết món ăn
//     *
//     * @param dishId ID của món ăn cần lấy
//     * @return Đối tượng Dish chứa đầy đủ thông tin, null nếu không tìm thấy
//     */
//    public Dish getDetailDish(int dishId) {
//        Dish dish = null;
//
//        String query =
//                "SELECT " +
//                        "    d.id, " +
//                        "    d.name, " +
//                        "    d.price, " +
//                        "    d.size, " +
//                        "    d.category, " +
//                        "    d.image_url, " +
//                        "    d.description, " +
//                        "    d.status, " +
//                        "    d.created_at, " +
//                        "    d.updated_at " +
//                        "FROM tbl_dish d " +
//                        "WHERE d.id = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            System.out.println("Đang lấy chi tiết món ăn với ID: " + dishId);
//
//            pstmt.setInt(1, dishId);
//
//            try (ResultSet rs = pstmt.executeQuery()) {
//                if (rs.next()) {
//                    dish = new Dish();
//                    dish.setId(rs.getInt("id"));
//                    dish.setName(rs.getString("name"));
//                    dish.setPrice(rs.getDouble("price"));
//                    dish.setSize(rs.getString("size"));
//                    dish.setCategory(rs.getString("category"));
//                    dish.setImageUrl(rs.getString("image_url"));
//                    dish.setDescription(rs.getString("description"));
//                    dish.setStatus(rs.getString("status"));
//                    dish.setCreatedAt(rs.getTimestamp("created_at"));
//                    dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//
//                    System.out.println("Đã tìm thấy món: " + dish.getName());
//                } else {
//                    System.out.println("Không tìm thấy món ăn với ID: " + dishId);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi lấy chi tiết món ăn: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return dish;
//    }
//}



//package buivan.pttk.dao;
//
//import buivan.pttk.model.Dish;
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//
//public class DishDAO {
//
//    /**
//     * Tìm kiếm món ăn theo tên (tìm kiếm gần đúng)
//     * Ví dụ: Nhập "phở" sẽ tìm thấy "Phở Bò Đặc Biệt"
//     */
//    public List<Dish> getListDishSearch(String dishName) {
//        List<Dish> listDish = new ArrayList<>();
//
//        // Sử dụng LIKE để tìm kiếm gần đúng (partial match)
//        String query = "SELECT * FROM Dish WHERE name LIKE ? ORDER BY name";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            // Thêm % trước và sau để tìm kiếm bất kỳ vị trí nào trong tên
//            // Ví dụ: "phở" → "%phở%"
//            pstmt.setString(1, "%" + dishName + "%");
//
//            ResultSet rs = pstmt.executeQuery();
//
//            while (rs.next()) {
//                Dish dish = new Dish();
//                dish.setId(rs.getInt("id"));
//                dish.setName(rs.getString("name"));
//                dish.setPrice(rs.getDouble("price"));
//                dish.setSize(rs.getString("size"));
//                dish.setCategory(rs.getString("category"));
//                dish.setImageUrl(rs.getString("image_url"));
//                dish.setDescription(rs.getString("description"));
//                dish.setCreatedAt(rs.getTimestamp("created_at"));
//                dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//
//                listDish.add(dish);
//            }
//
//            System.out.println("Tìm thấy " + listDish.size() + " món với từ khóa: " + dishName);
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi tìm kiếm món: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return listDish;
//    }
//
//
//
//    /**
//     * Lấy tất cả món ăn
//     */
//    public List<Dish> getAllDishes() {
//        List<Dish> listDish = new ArrayList<>();
//        String query = "SELECT * FROM Dish ORDER BY category, name";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            ResultSet rs = pstmt.executeQuery();
//
//            while (rs.next()) {
//                Dish dish = new Dish();
//                dish.setId(rs.getInt("id"));
//                dish.setName(rs.getString("name"));
//                dish.setPrice(rs.getDouble("price"));
//                dish.setSize(rs.getString("size"));
//                dish.setCategory(rs.getString("category"));
//                dish.setImageUrl(rs.getString("image_url"));
//                dish.setDescription(rs.getString("description"));
//                dish.setCreatedAt(rs.getTimestamp("created_at"));
//                dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//
//                listDish.add(dish);
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi lấy danh sách món: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return listDish;
//    }
//
//    /**
//     * Lấy món ăn theo ID
//     */
//    public Dish getDishById(int dishId) {
//        Dish dish = null;
//        String query = "SELECT * FROM Dish WHERE id = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setInt(1, dishId);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                dish = new Dish();
//                dish.setId(rs.getInt("id"));
//                dish.setName(rs.getString("name"));
//                dish.setPrice(rs.getDouble("price"));
//                dish.setSize(rs.getString("size"));
//                dish.setCategory(rs.getString("category"));
//                dish.setImageUrl(rs.getString("image_url"));
//                dish.setDescription(rs.getString("description"));
//                dish.setCreatedAt(rs.getTimestamp("created_at"));
//                dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi lấy món theo ID: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return dish;
//    }
//
//    /**
//     * Lấy thông tin chi tiết món ăn theo ID
//     * Sử dụng cho trang chi tiết món ăn
//     *
//     * @param dishId ID của món ăn cần lấy
//     * @return Đối tượng Dish chứa đầy đủ thông tin, null nếu không tìm thấy
//     */
//    public Dish getDetailDish(int dishId) {
//        Dish dish = null;
//
//        String query =
//                "SELECT " +
//                        "    d.id, " +
//                        "    d.name, " +
//                        "    d.price, " +
//                        "    d.size, " +
//                        "    d.category, " +
//                        "    d.image_url, " +
//                        "    d.description, " +
//                        "    d.created_at, " +
//                        "    d.updated_at " +
//                        "FROM Dish d " +
//                        "WHERE d.id = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            System.out.println("Đang lấy chi tiết món ăn với ID: " + dishId);
//
//            pstmt.setInt(1, dishId);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                dish = new Dish();
//                dish.setId(rs.getInt("id"));
//                dish.setName(rs.getString("name"));
//                dish.setPrice(rs.getDouble("price"));
//                dish.setSize(rs.getString("size"));
//                dish.setCategory(rs.getString("category"));
//                dish.setImageUrl(rs.getString("image_url"));
//                dish.setDescription(rs.getString("description"));
//                dish.setCreatedAt(rs.getTimestamp("created_at"));
//                dish.setUpdatedAt(rs.getTimestamp("updated_at"));
//
//                System.out.println("Đã tìm thấy món: " + dish.getName());
//            } else {
//                System.out.println("Không tìm thấy món ăn với ID: " + dishId);
//            }
//
//        } catch (SQLException e) {
//            System.err.println("Lỗi khi lấy chi tiết món ăn: " + e.getMessage());
//            e.printStackTrace();
//        }
//
//        return dish;
//    }
//
//}
