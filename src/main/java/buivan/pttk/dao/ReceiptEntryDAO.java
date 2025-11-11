package buivan.pttk.dao;

import buivan.pttk.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReceiptEntryDAO {



    /**
     * Lấy danh sách phiếu nhập theo nhà cung cấp
     * Dùng trong: SupplierDetailServlet (xem các lần nhập của supplier)
     */
    public List<ReceiptEntry> getEntriesBySupplierId(int supplierId) {
        List<ReceiptEntry> entries = new ArrayList<>();

        String sql =
                "SELECT " +
                        "    re.id, re.code, re.tax, re.discount, re.receipt_at, " +
                        "    re.supplier_invoice_number, re.inventory_staff_user_id, " +
                        "    re.supplier_id, re.created_at, re.updated_at, " +
                        "    s.name AS supplier_name, s.phone AS supplier_phone, " +
                        "    s.email AS supplier_email, s.address AS supplier_address, " +
                        "    u.full_name AS staff_name, u.email AS staff_email, " +
                        "    u.phone AS staff_phone, u.role AS staff_role, " +
                        " (SELECT COUNT(DISTINCT ingredient_id) FROM tbl_receipt_entry_item WHERE receipt_entry_id = re.id) AS item_count, " +
                        " (SELECT SUM(quantity * unit_price) FROM tbl_receipt_entry_item WHERE receipt_entry_id = re.id) AS total_value " +
                        "FROM tbl_receipt_entry re " +
                        "INNER JOIN tbl_supplier s ON re.supplier_id = s.id " +
                        "LEFT JOIN tbl_inventory_staff ist ON re.inventory_staff_user_id = ist.user_id " +
                        "LEFT JOIN tbl_user u ON ist.user_id = u.id " +
                        "WHERE re.supplier_id = ? " +
                        "ORDER BY re.receipt_at DESC";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, supplierId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    ReceiptEntry entry = new ReceiptEntry();
                    entry.setId(rs.getInt("id"));
                    entry.setCode(rs.getString("code"));
                    entry.setTax(rs.getDouble("tax"));
                    entry.setDiscount(rs.getDouble("discount"));
                    entry.setReceiptAt(rs.getTimestamp("receipt_at"));
                    entry.setSupplierInvoiceNumber(rs.getString("supplier_invoice_number"));
                    entry.setInventoryStaffUserId((Integer) rs.getObject("inventory_staff_user_id"));
                    entry.setSupplierId(rs.getInt("supplier_id"));
                    entry.setCreatedAt(rs.getTimestamp("created_at"));
                    entry.setUpdatedAt(rs.getTimestamp("updated_at"));

                    // Set Supplier
                    Supplier supplier = new Supplier();
                    supplier.setId(rs.getInt("supplier_id"));
                    supplier.setName(rs.getString("supplier_name"));
                    supplier.setPhone(rs.getString("supplier_phone"));
                    supplier.setEmail(rs.getString("supplier_email"));
                    supplier.setAddress(rs.getString("supplier_address"));
                    entry.setSupplier(supplier);

                    // Set InventoryStaff
                    Integer staffUserId = (Integer) rs.getObject("inventory_staff_user_id");
                    if (staffUserId != null) {
                        InventoryStaff staff = new InventoryStaff();
                        staff.setUserId(staffUserId);

                        User user = new User();
                        user.setId(staffUserId);
                        user.setFullName(rs.getString("staff_name"));
                        user.setEmail(rs.getString("staff_email"));
                        user.setPhone(rs.getString("staff_phone"));
                        user.setRole(rs.getString("staff_role"));
                        staff.setUser(user);

                        entry.setInventoryStaff(staff);
                    }

                    int itemCount = rs.getInt("item_count");
                    double totalValue = rs.getDouble("total_value");

                    // Gắn tạm vào servlet (bằng map hoặc attribute riêng)
                    // hoặc tạo 1 map để giữ giá trị tạm
                    entry.setTemporaryData("item_count", itemCount);
                    entry.setTemporaryData("total_value", totalValue);

                    entries.add(entry);
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách phiếu nhập: " + e.getMessage());
            e.printStackTrace();
        }

        return entries;
    }
    public List<ReceiptEntry> getEntriesBySupplierId(int supplierId, java.util.Date start, java.util.Date end) {
        List<ReceiptEntry> entries = new ArrayList<>();

        String sql =
                "SELECT " +
                        "    re.id, re.code, re.tax, re.discount, re.receipt_at, " +
                        "    re.supplier_invoice_number, re.inventory_staff_user_id, " +
                        "    re.supplier_id, re.created_at, re.updated_at, " +
                        "    s.name AS supplier_name, s.phone AS supplier_phone, " +
                        "    s.email AS supplier_email, s.address AS supplier_address, " +
                        "    u.full_name AS staff_name, u.email AS staff_email, " +
                        "    u.phone AS staff_phone, u.role AS staff_role, " +
                        " (SELECT COUNT(DISTINCT ingredient_id) FROM tbl_receipt_entry_item WHERE receipt_entry_id = re.id) AS item_count, " +
                        " (SELECT SUM(quantity * unit_price) FROM tbl_receipt_entry_item WHERE receipt_entry_id = re.id) AS total_value " +
                        "FROM tbl_receipt_entry re " +
                        "INNER JOIN tbl_supplier s ON re.supplier_id = s.id " +
                        "LEFT JOIN tbl_inventory_staff ist ON re.inventory_staff_user_id = ist.user_id " +
                        "LEFT JOIN tbl_user u ON ist.user_id = u.id " +
                        "WHERE re.supplier_id = ? " +
                        "AND re.receipt_at BETWEEN ? AND ? " +
                        "ORDER BY re.receipt_at DESC";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, supplierId);
            pstmt.setTimestamp(2, new Timestamp(start.getTime()));
            pstmt.setTimestamp(3, new Timestamp(end.getTime()));


            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    ReceiptEntry entry = new ReceiptEntry();
                    entry.setId(rs.getInt("id"));
                    entry.setCode(rs.getString("code"));
                    entry.setTax(rs.getDouble("tax"));
                    entry.setDiscount(rs.getDouble("discount"));
                    entry.setReceiptAt(rs.getTimestamp("receipt_at"));
                    entry.setSupplierInvoiceNumber(rs.getString("supplier_invoice_number"));
                    entry.setInventoryStaffUserId((Integer) rs.getObject("inventory_staff_user_id"));
                    entry.setSupplierId(rs.getInt("supplier_id"));
                    entry.setCreatedAt(rs.getTimestamp("created_at"));
                    entry.setUpdatedAt(rs.getTimestamp("updated_at"));

                    // Set Supplier
                    Supplier supplier = new Supplier();
                    supplier.setId(rs.getInt("supplier_id"));
                    supplier.setName(rs.getString("supplier_name"));
                    supplier.setPhone(rs.getString("supplier_phone"));
                    supplier.setEmail(rs.getString("supplier_email"));
                    supplier.setAddress(rs.getString("supplier_address"));
                    entry.setSupplier(supplier);

                    // Set InventoryStaff
                    Integer staffUserId = (Integer) rs.getObject("inventory_staff_user_id");
                    if (staffUserId != null) {
                        InventoryStaff staff = new InventoryStaff();
                        staff.setUserId(staffUserId);

                        User user = new User();
                        user.setId(staffUserId);
                        user.setFullName(rs.getString("staff_name"));
                        user.setEmail(rs.getString("staff_email"));
                        user.setPhone(rs.getString("staff_phone"));
                        user.setRole(rs.getString("staff_role"));
                        staff.setUser(user);

                        entry.setInventoryStaff(staff);
                    }

                    int itemCount = rs.getInt("item_count");
                    double totalValue = rs.getDouble("total_value");

                    // Gắn tạm vào servlet (bằng map hoặc attribute riêng)
                    // hoặc tạo 1 map để giữ giá trị tạm
                    entry.setTemporaryData("item_count", itemCount);
                    entry.setTemporaryData("total_value", totalValue);

                    entries.add(entry);
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách phiếu nhập: " + e.getMessage());
            e.printStackTrace();
        }

        return entries;
    }

    /**
     * Lấy chi tiết 1 phiếu nhập theo ID
     * Dùng trong: ReceiptEntryServlet (xem chi tiết 1 phiếu)
     */
    public ReceiptEntry getEntryDetailById(int entryId) {
        ReceiptEntry entry = null;

        String sql =
                "SELECT " +
                        "    re.id, re.code, re.tax, re.discount, re.receipt_at, " +
                        "    re.supplier_invoice_number, re.inventory_staff_user_id, " +
                        "    re.supplier_id, re.created_at, re.updated_at, " +
                        "    s.name AS supplier_name, s.phone AS supplier_phone, " +
                        "    s.email AS supplier_email, s.address AS supplier_address, " +
                        "    u.full_name AS staff_name, u.email AS staff_email, " +
                        "    u.phone AS staff_phone, u.role AS staff_role " +
                        "FROM tbl_receipt_entry re " +
                        "INNER JOIN tbl_supplier s ON re.supplier_id = s.id " +
                        "LEFT JOIN tbl_inventory_staff ist ON re.inventory_staff_user_id = ist.user_id " +
                        "LEFT JOIN tbl_user u ON ist.user_id = u.id " +
                        "WHERE re.id = ?";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, entryId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    entry = new ReceiptEntry();
                    entry.setId(rs.getInt("id"));
                    entry.setCode(rs.getString("code"));
                    entry.setTax(rs.getDouble("tax"));
                    entry.setDiscount(rs.getDouble("discount"));
                    entry.setReceiptAt(rs.getTimestamp("receipt_at"));
                    entry.setSupplierInvoiceNumber(rs.getString("supplier_invoice_number"));
                    entry.setInventoryStaffUserId((Integer) rs.getObject("inventory_staff_user_id"));
                    entry.setSupplierId(rs.getInt("supplier_id"));
                    entry.setCreatedAt(rs.getTimestamp("created_at"));
                    entry.setUpdatedAt(rs.getTimestamp("updated_at"));

                    // Set Supplier
                    Supplier supplier = new Supplier();
                    supplier.setId(rs.getInt("supplier_id"));
                    supplier.setName(rs.getString("supplier_name"));
                    supplier.setPhone(rs.getString("supplier_phone"));
                    supplier.setEmail(rs.getString("supplier_email"));
                    supplier.setAddress(rs.getString("supplier_address"));
                    entry.setSupplier(supplier);

                    // Set InventoryStaff
                    Integer staffUserId = (Integer) rs.getObject("inventory_staff_user_id");
                    if (staffUserId != null) {
                        InventoryStaff staff = new InventoryStaff();
                        staff.setUserId(staffUserId);

                        User user = new User();
                        user.setId(staffUserId);
                        user.setFullName(rs.getString("staff_name"));
                        user.setEmail(rs.getString("staff_email"));
                        user.setPhone(rs.getString("staff_phone"));
                        user.setRole(rs.getString("staff_role"));
                        staff.setUser(user);

                        entry.setInventoryStaff(staff);
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy chi tiết phiếu nhập: " + e.getMessage());
            e.printStackTrace();
        }

        return entry;
    }


}




//package buivan.pttk.dao;
//
//import buivan.pttk.model.*;
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import java.math.BigDecimal;
//
//public class ReceiptEntryDAO {
//
//    // Lấy danh sách phiếu nhập theo supplierId
//    public List<ReceiptEntry> getEntriesBySupplierId_0(int supplierId) {
//        List<ReceiptEntry> entries = new ArrayList<>();
//        String query = "SELECT * FROM ReceiptEntry WHERE SupplierId = ? ORDER BY receiptAt DESC";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            System.out.println("Querying ReceiptEntry for supplierId: " + supplierId);
//
//            pstmt.setInt(1, supplierId);
//            ResultSet rs = pstmt.executeQuery();
//
//            while (rs.next()) {
//                ReceiptEntry entry = new ReceiptEntry();
//                entry.setId(rs.getInt("id"));
//                entry.setReceiptAt(rs.getTimestamp("receiptAt"));
//                entry.setStatus(rs.getString("status"));
//                entry.setTotalPrice(rs.getBigDecimal("totalPrice"));
//                entry.setTotalAmount(rs.getInt("totalAmount"));
//                entry.setSupplierInvoiceNumber(rs.getString("supplier_invoice_number"));
//                entry.setNote(rs.getString("note"));
//                entry.setInventoryStaffUserId(rs.getInt("InventoryStaffUserId"));
//                entry.setSupplierId(rs.getInt("SupplierId"));
//                entry.setCreatedAt(rs.getTimestamp("created_at"));
//                entry.setUpdatedAt(rs.getTimestamp("updated_at"));
//
//                entries.add(entry);
//            }
//
//            System.out.println("Found " + entries.size() + " entries for supplier " + supplierId);
//
//        } catch (SQLException e) {
//            System.err.println("SQL Error in getEntriesBySupplierId: " + e.getMessage());
//            e.printStackTrace();
//        }
//        return entries;
//    }
//
//    public List<ReceiptEntry> getEntriesBySupplierId(int supplierId) {
//        List<ReceiptEntry> entries = new ArrayList<>();
//        String sql =
//                "SELECT re.id, re.receiptAt, re.status, re.supplier_invoice_number, " +
//                        "re.note, re.InventoryStaffUserId, re.SupplierId, re.created_at, re.updated_at, " +
//                        "COALESCE(SUM(ri.quantity),0) as total_quantity, " +
//                        "COALESCE(SUM(ri.quantity * ri.unit_price),0) as total_value, " +
//                        "u.fullName AS inventory_staff_name " +
//                        "FROM ReceiptEntry re " +
//                        "LEFT JOIN ReceiptEntryItem ri ON re.id = ri.ReceiptEntryId " +
//                        "LEFT JOIN InventoryStaff ist ON re.InventoryStaffUserId = ist.UserId " +
//                        "LEFT JOIN User u ON ist.UserId = u.id " +
//                        "WHERE re.SupplierId = ? " +
//                        "GROUP BY re.id, re.receiptAt, re.status, re.supplier_invoice_number, " +
//                        "re.note, re.InventoryStaffUserId, re.SupplierId, re.created_at, re.updated_at, u.fullName " +
//                        "ORDER BY re.receiptAt DESC";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//            pstmt.setInt(1, supplierId);
//            ResultSet rs = pstmt.executeQuery();
//            while (rs.next()) {
//                ReceiptEntry entry = new ReceiptEntry();
//                entry.setId(rs.getInt("id"));
//                entry.setReceiptAt(rs.getTimestamp("receiptAt"));
//                entry.setStatus(rs.getString("status"));
//                entry.setSupplierInvoiceNumber(rs.getString("supplier_invoice_number"));
//                entry.setNote(rs.getString("note"));
//                entry.setInventoryStaffUserId(rs.getInt("InventoryStaffUserId"));
//                entry.setSupplierId(rs.getInt("SupplierId"));
//                entry.setCreatedAt(rs.getTimestamp("created_at"));
//                entry.setUpdatedAt(rs.getTimestamp("updated_at"));
//                // Dẫn suất từ Item
//                entry.setTotalAmount(rs.getInt("total_quantity"));
//                entry.setTotalPrice(rs.getBigDecimal("total_value"));
//                entries.add(entry);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return entries;
//    }
//
//    // Lấy chi tiết 1 phiếu nhập theo ID
//    public ReceiptEntry getEntryDetailById(int entryId) {
//        ReceiptEntry entry = null;
//        String query = "SELECT * FROM ReceiptEntry WHERE id = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setInt(1, entryId);
//            ResultSet rs = pstmt.executeQuery();
//
//            if (rs.next()) {
//                entry = new ReceiptEntry();
//                entry.setId(rs.getInt("id"));
//                entry.setReceiptAt(rs.getTimestamp("receiptAt"));
//                entry.setStatus(rs.getString("status"));
//                entry.setTotalPrice(rs.getBigDecimal("totalPrice"));
//                entry.setTotalAmount(rs.getInt("totalAmount"));
//                entry.setSupplierInvoiceNumber(rs.getString("supplier_invoice_number"));
//                entry.setNote(rs.getString("note"));
//                entry.setInventoryStaffUserId(rs.getInt("InventoryStaffUserId"));
//                entry.setSupplierId(rs.getInt("SupplierId"));
//                entry.setCreatedAt(rs.getTimestamp("created_at"));
//                entry.setUpdatedAt(rs.getTimestamp("updated_at"));
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        return entry;
//    }
//
//    // Lấy danh sách chi tiết nguyên liệu trong phiếu nhập
//    public List<ReceiptEntryItem> getEntryItems(int entryId) {
//        List<ReceiptEntryItem> items = new ArrayList<>();
//        String query = "SELECT * FROM ReceiptEntryItem WHERE ReceiptEntryId = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(query)) {
//
//            pstmt.setInt(1, entryId);
//            ResultSet rs = pstmt.executeQuery();
//
//            while (rs.next()) {
//                ReceiptEntryItem item = new ReceiptEntryItem();
//                item.setId(rs.getInt("id"));
//                item.setQuantity(rs.getInt("quantity"));
//                item.setUnitPrice(rs.getBigDecimal("unit_price"));
//                item.setIngredientId(rs.getInt("IngredientId"));
//                item.setReceiptEntryId(rs.getInt("ReceiptEntryId"));
//                items.add(item);
//            }
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//
//        return items;
//    }
//
//    public List<ReceiptEntryItem> getEntryItemsFull(int entryId) {
//        List<ReceiptEntryItem> items = new ArrayList<>();
//        String sql =
//                "SELECT rei.id, rei.quantity, rei.unit_price, rei.IngredientId, rei.ReceiptEntryId, " +
//                        "i.name, i.category, i.price, (rei.quantity * rei.unit_price) AS lineTotal " +
//                        "FROM ReceiptEntryItem rei " +
//                        "JOIN Ingredient i ON rei.IngredientId = i.id " +
//                        "WHERE rei.ReceiptEntryId = ?";
//
//        try (Connection conn = DAO.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(sql)) {
//            pstmt.setInt(1, entryId);
//            ResultSet rs = pstmt.executeQuery();
//            while (rs.next()) {
//                ReceiptEntryItem item = new ReceiptEntryItem();
//                item.setId(rs.getInt("id"));
//                item.setQuantity(rs.getInt("quantity"));
//                item.setUnitPrice(rs.getBigDecimal("unit_price"));
//                item.setIngredientId(rs.getInt("IngredientId"));
//                item.setReceiptEntryId(rs.getInt("ReceiptEntryId"));
//                // Có thể gán thông tin nguyên liệu vào một object Ingredient
//                items.add(item);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return items;
//    }
//
//}
