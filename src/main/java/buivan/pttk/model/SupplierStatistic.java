package buivan.pttk.model;

public class SupplierStatistic {
    private int supplierId;
    private String supplierName;
    private int totalReceipts;      // Tổng số phiếu nhập
    private int totalItems;         // Tổng số lượng nguyên liệu nhập
    private double totalAmount;     // Tổng giá trị nhập

    public SupplierStatistic() {}

    public SupplierStatistic(int supplierId, String supplierName, int totalReceipts, int totalItems, double totalAmount) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.totalReceipts = totalReceipts;
        this.totalItems = totalItems;
        this.totalAmount = totalAmount;
    }

    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

    public int getTotalReceipts() { return totalReceipts; }
    public void setTotalReceipts(int totalReceipts) { this.totalReceipts = totalReceipts; }

    public int getTotalItems() { return totalItems; }
    public void setTotalItems(int totalItems) { this.totalItems = totalItems; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}
