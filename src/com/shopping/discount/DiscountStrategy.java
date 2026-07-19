package com.shopping.discount;

/**
 * Interface defining a discount policy strategy.
 */
public interface DiscountStrategy {
    String getCode();
    String getDescription();
    boolean isApplicable(double subtotal);
    double calculateDiscount(double subtotal);
}
