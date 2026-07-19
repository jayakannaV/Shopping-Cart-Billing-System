package com.shopping.discount;

/**
 * Implementation of percentage-based discount strategy.
 */
public class PercentageDiscount implements DiscountStrategy {
    private final String code;
    private final double percentage;
    private final double minSubtotal;
    private final String description;

    public PercentageDiscount(String code, double percentage, double minSubtotal, String description) {
        if (percentage <= 0 || percentage > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100.");
        }
        this.code = code.toUpperCase();
        this.percentage = percentage;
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
        return (subtotal * percentage) / 100.0;
    }
}
