package com.shopping.service;

import com.shopping.model.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages available products using HashMap for fast lookup and ArrayList for listing.
 */
public class ProductCatalog {
    // HashMap mapping Product ID -> Product object
    private final Map<String, Product> productMap = new HashMap<>();

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        productMap.put(product.getId().toUpperCase(), product);
    }

    public Product getProduct(String id) {
        if (id == null) return null;
        return productMap.get(id.trim().toUpperCase());
    }

    public boolean hasProduct(String id) {
        return id != null && productMap.containsKey(id.trim().toUpperCase());
    }

    /**
     * Returns an ordered ArrayList of all products in the catalog.
     */
    public List<Product> getAllProducts() {
        return new ArrayList<>(productMap.values());
    }

    public int getProductCount() {
        return productMap.size();
    }
}
