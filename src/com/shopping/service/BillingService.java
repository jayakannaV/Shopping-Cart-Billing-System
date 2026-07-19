package com.shopping.service;

import com.shopping.discount.DiscountStrategy;
import com.shopping.model.Bill;
import com.shopping.model.BillItem;
import com.shopping.model.CartItem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Service responsible for calculating totals, applying discounts, taxes, and creating finalized Bill receipts.
 */
public class BillingService {
    private final double taxRate; // Percentage e.g. 8.0 for 8%

    public BillingService(double taxRate) {
        if (taxRate < 0) {
            throw new IllegalArgumentException("Tax rate cannot be negative.");
        }
        this.taxRate = taxRate;
    }

    public Bill generateBill(ShoppingCart cart, DiscountStrategy discount) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalArgumentException("Cannot generate bill for an empty cart.");
        }

        String billId = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        LocalDateTime now = LocalDateTime.now();

        // Convert CartItems to BillItems using ArrayList
        List<BillItem> billItems = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            billItems.add(new BillItem(
                cartItem.getProduct().getId(),
                cartItem.getProduct().getName(),
                cartItem.getProduct().getPrice(),
                cartItem.getQuantity()
            ));
        }

        double subtotal = cart.getSubtotal();
        String discountCode = "NONE";
        String discountDesc = "No Discount Applied";
        double discountAmount = 0.0;

        if (discount != null && discount.isApplicable(subtotal)) {
            discountCode = discount.getCode();
            discountDesc = discount.getDescription();
            discountAmount = discount.calculateDiscount(subtotal);
        }

        double taxableSubtotal = Math.max(0.0, subtotal - discountAmount);
        double taxAmount = (taxableSubtotal * taxRate) / 100.0;
        double grandTotal = taxableSubtotal + taxAmount;

        return new Bill(
            billId, now, billItems, subtotal,
            discountCode, discountDesc, discountAmount,
            taxRate, taxAmount, grandTotal
        );
    }
}
