package buivan.pttk.model;

import java.util.Date;

public class ReceiptEntryItem {
    private int id;
    private int quantity;
    private double unitPrice;
    private Date expiryDate;
    private int ingredientId;
    private int receiptEntryId;

    private Ingredient ingredient;

    public ReceiptEntryItem() {}

    public ReceiptEntryItem(int id, int quantity, double unitPrice, Date expiryDate,
                            int ingredientId, int receiptEntryId) {
        this.id = id;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.expiryDate = expiryDate;
        this.ingredientId = ingredientId;
        this.receiptEntryId = receiptEntryId;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public Date getExpiryDate() { return expiryDate; }
    public void setExpiryDate(Date expiryDate) { this.expiryDate = expiryDate; }

    public int getIngredientId() { return ingredientId; }
    public void setIngredientId(int ingredientId) { this.ingredientId = ingredientId; }

    public int getReceiptEntryId() { return receiptEntryId; }
    public void setReceiptEntryId(int receiptEntryId) { this.receiptEntryId = receiptEntryId; }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
    }
}



//package buivan.pttk.model;
//
//import java.math.BigDecimal;
//
//public class ReceiptEntryItem {
//    private int id;
//    private int quantity;
//    private BigDecimal unitPrice;
//    private int ingredientId;
//    private int receiptEntryId;
//
//    public ReceiptEntryItem() {}
//
//    public ReceiptEntryItem(int id, int quantity, BigDecimal unitPrice, int ingredientId, int receiptEntryId) {
//        this.id = id;
//        this.quantity = quantity;
//        this.unitPrice = unitPrice;
//        this.ingredientId = ingredientId;
//        this.receiptEntryId = receiptEntryId;
//    }
//
//    // Getters and Setters
//    public int getId() { return id; }
//    public void setId(int id) { this.id = id; }
//
//    public int getQuantity() { return quantity; }
//    public void setQuantity(int quantity) { this.quantity = quantity; }
//
//    public BigDecimal getUnitPrice() { return unitPrice; }
//    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
//
//    public int getIngredientId() { return ingredientId; }
//    public void setIngredientId(int ingredientId) { this.ingredientId = ingredientId; }
//
//    public int getReceiptEntryId() { return receiptEntryId; }
//    public void setReceiptEntryId(int receiptEntryId) { this.receiptEntryId = receiptEntryId; }
//}
