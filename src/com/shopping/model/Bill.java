package com.shopping.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Immutable object representing an itemized finalized bill/receipt.
 */
public class Bill {
    private final String billId;
    private final LocalDateTime timestamp;
    private final List<BillItem> items;
    private final double subtotal;
    private final String discountCode;
    private final String discountDescription;
    private final double discountAmount;
    private final double taxRate;
    private final double taxAmount;
    private final double grandTotal;

    public Bill(String billId, LocalDateTime timestamp, List<BillItem> items,
                double subtotal, String discountCode, String discountDescription,
                double discountAmount, double taxRate, double taxAmount, double grandTotal) {
        this.billId = billId;
        this.timestamp = timestamp;
        this.items = new ArrayList<>(items); // Defensive copy using ArrayList
        this.subtotal = subtotal;
        this.discountCode = discountCode;
        this.discountDescription = discountDescription;
        this.discountAmount = discountAmount;
        this.taxRate = taxRate;
        this.taxAmount = taxAmount;
        this.grandTotal = grandTotal;
    }

    public String getBillId() {
        return billId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public List<BillItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public double getSubtotal() {
        return subtotal;
    }

    public String getDiscountCode() {
        return discountCode;
    }

    public String getDiscountDescription() {
        return discountDescription;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getTaxAmount() {
        return taxAmount;
    }

    public double getGrandTotal() {
        return grandTotal;
    }
}
