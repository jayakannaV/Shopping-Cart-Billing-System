package com.shopping.discount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages active discount promo codes using HashMap and ArrayList.
 */
public class DiscountManager {
    // HashMap for fast O(1) promo code resolution
    private final Map<String, DiscountStrategy> discountMap = new HashMap<>();

    public void registerDiscount(DiscountStrategy discount) {
        if (discount == null) {
            throw new IllegalArgumentException("Discount strategy cannot be null.");
        }
        discountMap.put(discount.getCode().toUpperCase(), discount);
    }

    public DiscountStrategy getDiscount(String code) {
        if (code == null) return null;
        return discountMap.get(code.trim().toUpperCase());
    }

    /**
     * Returns a list of all registered discounts using ArrayList.
     */
    public List<DiscountStrategy> getAllDiscounts() {
        return new ArrayList<>(discountMap.values());
    }

    public boolean hasDiscount(String code) {
        return code != null && discountMap.containsKey(code.trim().toUpperCase());
    }
}
