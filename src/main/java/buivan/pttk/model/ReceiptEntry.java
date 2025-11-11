package buivan.pttk.model;

import java.util.Date;
import java.util.Map;

public class ReceiptEntry {
    private int id;
    private String code;
    private Double tax;
    private Double discount;
    private Date receiptAt;
    private String supplierInvoiceNumber;
    private Integer inventoryStaffUserId;
    private int supplierId;
    private Date createdAt;
    private Date updatedAt;

    private Supplier supplier;
    private InventoryStaff inventoryStaff;

    public ReceiptEntry() {}

    public ReceiptEntry(int id, String code, Double tax, Double discount, Date receiptAt,
                        String supplierInvoiceNumber, Integer inventoryStaffUserId, int supplierId,
                        Date createdAt, Date updatedAt) {
        this.id = id;
        this.code = code;
        this.tax = tax;
        this.discount = discount;
        this.receiptAt = receiptAt;
        this.supplierInvoiceNumber = supplierInvoiceNumber;
        this.inventoryStaffUserId = inventoryStaffUserId;
        this.supplierId = supplierId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Double getTax() { return tax; }
    public void setTax(Double tax) { this.tax = tax; }

    public Double getDiscount() { return discount; }
    public void setDiscount(Double discount) { this.discount = discount; }

    public Date getReceiptAt() { return receiptAt; }
    public void setReceiptAt(Date receiptAt) { this.receiptAt = receiptAt; }

    public String getSupplierInvoiceNumber() { return supplierInvoiceNumber; }
    public void setSupplierInvoiceNumber(String supplierInvoiceNumber) {
        this.supplierInvoiceNumber = supplierInvoiceNumber;
    }

    public Integer getInventoryStaffUserId() { return inventoryStaffUserId; }
    public void setInventoryStaffUserId(Integer inventoryStaffUserId) {
        this.inventoryStaffUserId = inventoryStaffUserId;
    }

    public int getSupplierId() { return supplierId; }
    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public InventoryStaff getInventoryStaff() {
        return inventoryStaff;
    }

    public void setInventoryStaff(InventoryStaff inventoryStaff) {
        this.inventoryStaff = inventoryStaff;
    }

    private transient java.util.Map<String, Object> temporaryData = new java.util.HashMap<>();

    public void setTemporaryData(String key, Object value) {
        temporaryData.put(key, value);
    }

    public Object getTemporaryData(String key) {
        return temporaryData.get(key);
    }
    public Map<String, Object> getTemporaryData() {
        return temporaryData;
    }

    public void setTemporaryData(Map<String, Object> temporaryData) {
        this.temporaryData = temporaryData;
    }
}



//package buivan.pttk.model;
//
//import java.math.BigDecimal;
//import java.util.Date;
//
//public class ReceiptEntry {
//    private int id;
//    private Date receiptAt;
//    private String status;
//    private BigDecimal totalPrice;
//    private int totalAmount;
//    private String supplierInvoiceNumber;
//    private String note;
//    private Integer inventoryStaffUserId;
//    private int supplierId;
//    private Date createdAt;
//    private Date updatedAt;
//
//    public ReceiptEntry() {}
//
//    public ReceiptEntry(int id, Date receiptAt, String status, BigDecimal totalPrice, int totalAmount,
//                        String supplierInvoiceNumber, String note,
//                        Integer inventoryStaffUserId, int supplierId,
//                        Date createdAt, Date updatedAt) {
//        this.id = id;
//        this.receiptAt = receiptAt;
//        this.status = status;
//        this.totalPrice = totalPrice;
//        this.totalAmount = totalAmount;
//        this.supplierInvoiceNumber = supplierInvoiceNumber;
//        this.note = note;
//        this.inventoryStaffUserId = inventoryStaffUserId;
//        this.supplierId = supplierId;
//        this.createdAt = createdAt;
//        this.updatedAt = updatedAt;
//    }
//
//    // Getters and Setters
//    public int getId() { return id; }
//    public void setId(int id) { this.id = id; }
//
//    public Date getReceiptAt() { return receiptAt; }
//    public void setReceiptAt(Date receiptAt) { this.receiptAt = receiptAt; }
//
//    public String getStatus() { return status; }
//    public void setStatus(String status) { this.status = status; }
//
//    public BigDecimal getTotalPrice() { return totalPrice; }
//    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
//
//    public int getTotalAmount() { return totalAmount; }
//    public void setTotalAmount(int totalAmount) { this.totalAmount = totalAmount; }
//
//    public String getSupplierInvoiceNumber() { return supplierInvoiceNumber; }
//    public void setSupplierInvoiceNumber(String supplierInvoiceNumber) {
//        this.supplierInvoiceNumber = supplierInvoiceNumber;
//    }
//
//    public String getNote() { return note; }
//    public void setNote(String note) { this.note = note; }
//
//    public Integer getInventoryStaffUserId() { return inventoryStaffUserId; }
//    public void setInventoryStaffUserId(Integer inventoryStaffUserId) {
//        this.inventoryStaffUserId = inventoryStaffUserId;
//    }
//
//    public int getSupplierId() { return supplierId; }
//    public void setSupplierId(int supplierId) { this.supplierId = supplierId; }
//
//    public Date getCreatedAt() { return createdAt; }
//    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
//
//    public Date getUpdatedAt() { return updatedAt; }
//    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
//}
