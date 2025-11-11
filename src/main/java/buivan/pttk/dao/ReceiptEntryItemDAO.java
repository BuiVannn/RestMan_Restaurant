package buivan.pttk.dao;

import buivan.pttk.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReceiptEntryItemDAO {

    /**
     * Lấy danh sách item của một phiếu nhập
     * Mỗi item có thông tin Ingredient đầy đủ
     */
    public List<ReceiptEntryItem> getItemsByReceiptEntryId(int receiptEntryId) {
        List<ReceiptEntryItem> items = new ArrayList<>();

        String sql =
                "SELECT " +
                        "    rei.id, rei.quantity, rei.unit_price, rei.expiry_date, " +
                        "    rei.ingredient_id, rei.receipt_entry_id, " +
                        "    i.name AS ingredient_name, i.category AS ingredient_category, " +
                        "    i.price AS ingredient_price, " +
                        "    i.unit AS ingredient_unit " +
                        "FROM tbl_receipt_entry_item rei " +
                        "INNER JOIN tbl_ingredient i ON rei.ingredient_id = i.id " +
                        "WHERE rei.receipt_entry_id = ? " +
                        "ORDER BY rei.id";

        try (Connection conn = DAO.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, receiptEntryId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    // Tạo ReceiptEntryItem
                    ReceiptEntryItem item = new ReceiptEntryItem();
                    item.setId(rs.getInt("id"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setUnitPrice(rs.getDouble("unit_price"));
                    item.setExpiryDate(rs.getTimestamp("expiry_date"));
                    item.setIngredientId(rs.getInt("ingredient_id"));
                    item.setReceiptEntryId(rs.getInt("receipt_entry_id"));

                    // Tạo Ingredient object và gán vào item
                    Ingredient ingredient = new Ingredient();
                    ingredient.setId(rs.getInt("ingredient_id"));
                    ingredient.setName(rs.getString("ingredient_name"));
                    ingredient.setCategory(rs.getString("ingredient_category"));
                    ingredient.setPrice(rs.getDouble("ingredient_price"));
                    ingredient.setUnit(rs.getString("ingredient_unit"));
                    item.setIngredient(ingredient);

                    items.add(item);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách item: " + e.getMessage());
            e.printStackTrace();
        }

        return items;
    }
}
