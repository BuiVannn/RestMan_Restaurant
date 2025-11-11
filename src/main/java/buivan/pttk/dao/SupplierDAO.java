package buivan.pttk.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import buivan.pttk.model.Supplier;
import buivan.pttk.model.SupplierStatistic;

public class SupplierDAO {

    /**
     * Lấy tất cả nhà cung cấp
     */
    public List<Supplier> getAllSuppliers() {
        List<Supplier> suppliers = new ArrayList<>();
        String query = "SELECT * FROM tbl_supplier ORDER BY name";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Supplier supplier = new Supplier();
                supplier.setId(rs.getInt("id"));
                supplier.setName(rs.getString("name"));
                supplier.setPhone(rs.getString("phone"));
                supplier.setEmail(rs.getString("email"));
                supplier.setAddress(rs.getString("address"));

                suppliers.add(supplier);
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách nhà cung cấp: " + e.getMessage());
            e.printStackTrace();
        }

        return suppliers;
    }

    /**
     * Lấy nhà cung cấp theo ID
     */
    public Supplier getSupplierById(int id) {
        Supplier supplier = null;
        String query = "SELECT * FROM tbl_supplier WHERE id = ?";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    supplier = new Supplier();
                    supplier.setId(rs.getInt("id"));
                    supplier.setName(rs.getString("name"));
                    supplier.setPhone(rs.getString("phone"));
                    supplier.setEmail(rs.getString("email"));
                    supplier.setAddress(rs.getString("address"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy nhà cung cấp theo ID: " + e.getMessage());
            e.printStackTrace();
        }

        return supplier;
    }

    /**
     * Thống kê nhà cung cấp theo khoảng thời gian
     * JOIN nhiều bảng để tính toán số lượng nhập hàng
     */
    public List<SupplierStatistic> getStatisticsByPeriod(java.util.Date start, java.util.Date end) {
        List<SupplierStatistic> stats = new ArrayList<>();

        String sql =
                "SELECT " +
                        "    s.id AS supplier_id, " +
                        "    s.name AS supplier_name, " +
                        "    COUNT(DISTINCT re.id) AS total_receipts, " +
                        "    COALESCE(SUM(rei.quantity), 0) AS total_items, " +
                        "    COALESCE(SUM(rei.quantity * rei.unit_price), 0) AS total_amount " +
                        "FROM tbl_supplier s " +
                        "LEFT JOIN tbl_receipt_entry re ON s.id = re.supplier_id " +
                        "    AND re.receipt_at BETWEEN ? AND ? " +
                        "LEFT JOIN tbl_receipt_entry_item rei ON re.id = rei.receipt_entry_id " +
                        "GROUP BY s.id, s.name " +
                        "HAVING COUNT(DISTINCT re.id) > 0 " +
                        "ORDER BY total_items DESC";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setTimestamp(1, new Timestamp(start.getTime()));
            pstmt.setTimestamp(2, new Timestamp(end.getTime()));

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    SupplierStatistic stat = new SupplierStatistic();
                    stat.setSupplierId(rs.getInt("supplier_id"));
                    stat.setSupplierName(rs.getString("supplier_name"));
                    stat.setTotalReceipts(rs.getInt("total_receipts"));
                    stat.setTotalItems(rs.getInt("total_items"));
                    stat.setTotalAmount(rs.getDouble("total_amount"));
                    stats.add(stat);
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi thống kê nhà cung cấp: " + e.getMessage());
            e.printStackTrace();
        }

        return stats;
    }
}

//package buivan.pttk.dao;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import buivan.pttk.model.Supplier;
//import buivan.pttk.model.SupplierStatistic;
//
//public class SupplierDAO {
//
//    public List<Supplier> getAllSuppliers() {
//        List<Supplier> suppliers = new ArrayList<>();
//        String query = "SELECT * FROM Supplier ORDER BY name";
//
//        try (Connection con = DAO.getConnection();
//             Statement stmt = con.createStatement();
//             ResultSet rs = stmt.executeQuery(query)) {
//
//            while (rs.next()) {
//                Supplier supplier = new Supplier();
//                supplier.setId(rs.getInt("id"));
//                supplier.setName(rs.getString("name"));
//                supplier.setAddress(rs.getString("address"));
//                supplier.setPhone(rs.getString("phone"));
//                supplier.setEmail(rs.getString("email"));
//
//                suppliers.add(supplier);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        return suppliers;
//    }
//
//    public Supplier getSupplierById(int id) {
//        Supplier supplier = null;
//        String query = "SELECT * FROM Supplier WHERE id = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setInt(1, id);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                supplier = new Supplier();
//                supplier.setId(rs.getInt("id"));
//                supplier.setName(rs.getString("name"));
//                supplier.setPhone(rs.getString("phone"));
//                supplier.setEmail(rs.getString("email"));
//                supplier.setAddress(rs.getString("address"));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return supplier;
//    }
//
//    public List<SupplierStatistic> getStatisticByPeriod(Date start, Date end) {
//        List<SupplierStatistic> stats = new ArrayList<>();
//        String query = "SELECT s.id, s.name, COUNT(DISTINCT re.id) AS totalReceipts, " +
//                "SUM(rei.quantity) AS totalItems, SUM(re.totalPrice) AS totalAmount " +
//                "FROM Supplier s " +
//                "JOIN ReceiptEntry re ON s.id = re.supplierId " +
//                "JOIN ReceiptEntryItem rei ON re.id = rei.receiptEntryId " +
//                "WHERE re.receiptAt BETWEEN ? AND ? " +
//                "GROUP BY s.id, s.name";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setDate(1, new java.sql.Date(start.getTime()));
//            pstmt.setDate(2, new java.sql.Date(end.getTime()));
//            ResultSet rs = pstmt.executeQuery();
//
//            while (rs.next()) {
//                SupplierStatistic stat = new SupplierStatistic();
//                stat.setSupplierId(rs.getInt("id"));
//                stat.setSupplierName(rs.getString("name"));
//                stat.setTotalReceipts(rs.getInt("totalReceipts"));
//                stat.setTotalItems(rs.getInt("totalItems"));
//                stat.setTotalAmount(rs.getDouble("totalAmount"));
//                stats.add(stat);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return stats;
//    }
//
//    public List<SupplierStatistic> getStatisticsByPeriod(Date start, Date end) {
//        List<SupplierStatistic> stats = new ArrayList<>();
//        String sql =
//                "SELECT s.id, s.name, " +
//                        "COUNT(DISTINCT re.id) AS totalReceipts, " +
//                        "COALESCE(SUM(ri.quantity),0) AS totalItems, " +
//                        "COALESCE(SUM(ri.quantity * ri.unit_price),0) AS totalAmount " +
//                        "FROM Supplier s " +
//                        "LEFT JOIN ReceiptEntry re ON s.id = re.SupplierId " +
//                        "LEFT JOIN ReceiptEntryItem ri ON re.id = ri.ReceiptEntryId " +
//                        "WHERE re.receiptAt BETWEEN ? AND ? " +
//                        "GROUP BY s.id, s.name " +
//                        "ORDER BY totalAmount DESC";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//            pstmt.setDate(1, new java.sql.Date(start.getTime()));
//            pstmt.setDate(2, new java.sql.Date(end.getTime()));
//            ResultSet rs = pstmt.executeQuery();
//            while (rs.next()) {
//                SupplierStatistic stat = new SupplierStatistic();
//                stat.setSupplierId(rs.getInt("id"));
//                stat.setSupplierName(rs.getString("name"));
//                stat.setTotalReceipts(rs.getInt("totalReceipts"));
//                stat.setTotalItems(rs.getInt("totalItems"));
//                stat.setTotalAmount(rs.getDouble("totalAmount"));
//                stats.add(stat);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return stats;
//    }
//
//}
