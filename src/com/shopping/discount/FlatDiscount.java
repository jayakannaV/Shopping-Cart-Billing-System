package com.shopping.discount;

/**
 * Implementation of flat amount off discount strategy.
 */
public class FlatDiscount implements DiscountStrategy {
    private final String code;
    private final double discountAmount;
    private final double minSubtotal;
    private final String description;

    public FlatDiscount(String code, double discountAmount, double minSubtotal, String description) {
        if (discountAmount <= 0) {
            throw new IllegalArgumentException("Discount amount must be positive.");
        }
        this.code = code.toUpperCase();
        this.discountAmount = discountAmount;
        this.minSubtotal = minSubtotal;
        this.description = description;
    }

    @Override
    public String getCode() {
        return code;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public boolean isApplicable(double subtotal) {
        return subtotal >= minSubtotal;
    }

    @Override
    public double calculateDiscount(double subtotal) {
        if (!isApplicable(subtotal)) {
            return 0.0;
        }
        // Discount cannot exceed subtotal
        return Math.min(discountAmount, subtotal);
    }
}
