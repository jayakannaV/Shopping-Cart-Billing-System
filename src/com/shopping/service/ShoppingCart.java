package com.shopping.service;

import com.shopping.model.CartItem;
import com.shopping.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages cart items using HashMap for O(1) item management and ArrayList for listing items.
 */
public class ShoppingCart {
    // HashMap mapping Product ID -> CartItem
    private final Map<String, CartItem> itemMap = new HashMap<>();

    /**
     * Add product to cart or increment quantity if already present.
     */
    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        String productId = product.getId().toUpperCase();
        if (itemMap.containsKey(productId)) {
            CartItem existingItem = itemMap.get(productId);
            existingItem.incrementQuantity(quantity);
        } else {
            itemMap.put(productId, new CartItem(product, quantity));
        }
    }

    /**
     * Remove item completely from cart.
     */
    public boolean removeItem(String productId) {
        if (productId == null) return false;
        return itemMap.remove(productId.trim().toUpperCase()) != null;
    }

    /**
     * Update quantity of an item in cart. If new quantity is 0 or less, remove item.
     */
    public void updateQuantity(String productId, int newQuantity) {
        if (productId == null) return;
        String key = productId.trim().toUpperCase();
        if (!itemMap.containsKey(key)) {
            throw new IllegalArgumentException("Item not found in cart: " + productId);
        }

        if (newQuantity <= 0) {
            itemMap.remove(key);
        } else {
            itemMap.get(key).setQuantity(newQuantity);
        }
    }

    /**
     * Returns an ArrayList of current cart items.
     */
    public List<CartItem> getItems() {
        return new ArrayList<>(itemMap.values());
    }

    /**
     * Calculate subtotal of all items in cart.
     */
    public double getSubtotal() {
        double subtotal = 0.0;
        for (CartItem item : itemMap.values()) {
            subtotal += item.getItemTotal();
        }
        return subtotal;
    }

    public void clear() {
        itemMap.clear();
    }

    public boolean isEmpty() {
        return itemMap.isEmpty();
    }

    public int getItemCount() {
        int totalQuantity = 0;
        for (CartItem item : itemMap.values()) {
            totalQuantity += item.getQuantity();
        }
        return totalQuantity;
    }
}
