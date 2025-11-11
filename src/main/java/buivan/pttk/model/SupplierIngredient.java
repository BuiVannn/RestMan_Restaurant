package buivan.pttk.model;

public class SupplierIngredient {
    private int id;
    private int supplierId;
    private int ingredientId;

    public SupplierIngredient() {}

    public SupplierIngredient(int id, int supplierId, int ingredientId) {
        this.id = id;
        this.supplierId = supplierId;
        this.ingredientId = ingredientId;
    }

    // Getters và Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getSupplierId() {
        return supplierId;
    }
    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public int getIngredientId() {
        return ingredientId;
    }
    public void setIngredientId(int ingredientId) {
        this.ingredientId = ingredientId;
    }
}
