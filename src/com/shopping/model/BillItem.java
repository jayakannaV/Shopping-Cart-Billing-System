package com.shopping.model;

/**
 * Snapshot of a purchased item on a generated Bill.
 */
public class BillItem {
    private final String productId;
    private final String productName;
    private final double unitPrice;
    private final int quantity;
    private final double totalPrice;

    public BillItem(String productId, String productName, double unitPrice, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.totalPrice = unitPrice * quantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}
