package com.shopping.model;

/**
 * Represents a line item in the shopping cart.
 */
public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        this.quantity = quantity;
    }

    public void incrementQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Increment amount must be positive.");
        }
        this.quantity += amount;
    }

    public void decrementQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Decrement amount must be positive.");
        }
        if (this.quantity - amount <= 0) {
            throw new IllegalArgumentException("Quantity cannot drop to zero or negative.");
        }
        this.quantity -= amount;
    }

    public double getItemTotal() {
        return product.getPrice() * quantity;
    }
}
