package com.shopping;

import com.shopping.discount.DiscountManager;
import com.shopping.discount.DiscountStrategy;
import com.shopping.discount.FlatDiscount;
import com.shopping.discount.PercentageDiscount;
import com.shopping.model.Bill;
import com.shopping.model.CartItem;
import com.shopping.model.Product;
import com.shopping.service.BillingService;
import com.shopping.service.ProductCatalog;
import com.shopping.service.ShoppingCart;
import com.shopping.util.ReceiptFormatter;

import java.util.List;
import java.util.Scanner;

/**
 * Main interactive console entry point for the Shopping Cart & Billing System.
 */
public class Main {
    private static final ProductCatalog catalog = new ProductCatalog();
    private static final ShoppingCart cart = new ShoppingCart();
    private static final DiscountManager discountManager = new DiscountManager();
    private static final BillingService billingService = new BillingService(8.0); // 8% tax
    private static DiscountStrategy appliedDiscount = null;

    public static void main(String[] args) {
        initSampleData();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==========================================================================");
        System.out.println("            WELCOME TO THE SHOPPING CART & BILLING SYSTEM                 ");
        System.out.println("==========================================================================");

        while (running) {
            printMainMenu();
            System.out.print("Select an option (1-8): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    displayCatalog();
                    break;
                case "2":
                    addItemToCart(scanner);
                    break;
                case "3":
                    removeItemFromCart(scanner);
                    break;
                case "4":
                    updateCartQuantity(scanner);
                    break;
                case "5":
                    displayCart();
                    break;
                case "6":
                    applyDiscountCode(scanner);
                    break;
                case "7":
                    checkout();
                    break;
                case "8":
                    running = false;
                    System.out.println("\nThank you for using the Shopping Cart & Billing System. Goodbye!");
                    break;
                default:
                    System.out.println("\n[Error] Invalid choice! Please enter a number between 1 and 8.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void initSampleData() {
        // Populate ProductCatalog (using HashMap internally)
        catalog.addProduct(new Product("P101", "Wireless Ergonomic Mouse", 29.99, "Electronics"));
        catalog.addProduct(new Product("P102", "Mechanical Gaming Keyboard", 89.50, "Electronics"));
        catalog.addProduct(new Product("P103", "4K Ultra HD Monitor 27\"", 299.99, "Electronics"));
        catalog.addProduct(new Product("P104", "Noise Canceling Headphones", 149.00, "Audio"));
        catalog.addProduct(new Product("P105", "USB-C Multiport Adapter", 19.99, "Accessories"));
        catalog.addProduct(new Product("P106", "Stainless Steel Water Bottle", 15.49, "Home"));

        // Populate DiscountManager (using HashMap internally)
        discountManager.registerDiscount(new PercentageDiscount("SAVE10", 10.0, 50.0, "10% off on orders over $50"));
        discountManager.registerDiscount(new PercentageDiscount("MEGA20", 20.0, 200.0, "20% off on orders over $200"));
        discountManager.registerDiscount(new FlatDiscount("FLAT15", 15.0, 75.0, "$15 flat discount on orders over $75"));
        discountManager.registerDiscount(new FlatDiscount("WELCOME5", 5.0, 0.0, "$5 flat welcome discount with no minimum"));
    }

    private static void printMainMenu() {
        System.out.println("--------------------------------------------------------------------------");
        System.out.println(" MAIN MENU");
        System.out.println(" 1. Browse Product Catalog");
        System.out.println(" 2. Add Item to Cart");
        System.out.println(" 3. Remove Item from Cart");
        System.out.println(" 4. Update Item Quantity");
        System.out.println(" 5. View Shopping Cart");
        System.out.println(" 6. Apply Discount Promo Code");
        System.out.println(" 7. Checkout & Print Itemized Bill");
        System.out.println(" 8. Exit");
        System.out.println("--------------------------------------------------------------------------");
    }

    private static void displayCatalog() {
        List<Product> products = catalog.getAllProducts(); // Uses ArrayList
        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println(" AVAILABLE PRODUCTS IN CATALOG");
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf(" %-6s | %-32s | %-12s | %-10s\n", "ID", "NAME", "CATEGORY", "PRICE");
        System.out.println("--------------------------------------------------------------------------");
        for (Product p : products) {
            System.out.printf(" %-6s | %-32s | %-12s | $%8.2f\n", p.getId(), p.getName(), p.getCategory(), p.getPrice());
        }
        System.out.println("--------------------------------------------------------------------------");
    }

    private static void addItemToCart(Scanner scanner) {
        displayCatalog();
        System.out.print("Enter Product ID to add: ");
        String productId = scanner.nextLine().trim().toUpperCase();

        if (!catalog.hasProduct(productId)) {
            System.out.println("[Error] Product with ID '" + productId + "' not found.");
            return;
        }

        System.out.print("Enter Quantity: ");
        try {
            int qty = Integer.parseInt(scanner.nextLine().trim());
            if (qty <= 0) {
                System.out.println("[Error] Quantity must be at least 1.");
                return;
            }
            Product product = catalog.getProduct(productId); // HashMap lookup
            cart.addItem(product, qty);
            System.out.printf("[Success] Added %d x '%s' to cart.\n", qty, product.getName());
        } catch (NumberFormatException e) {
            System.out.println("[Error] Invalid quantity number format.");
        }
    }

    private static void removeItemFromCart(Scanner scanner) {
        if (cart.isEmpty()) {
            System.out.println("[Info] Your shopping cart is empty.");
            return;
        }
        displayCart();
        System.out.print("Enter Product ID to remove: ");
        String productId = scanner.nextLine().trim().toUpperCase();

        if (cart.removeItem(productId)) {
            System.out.println("[Success] Product '" + productId + "' removed from cart.");
        } else {
            System.out.println("[Error] Product ID '" + productId + "' is not in your cart.");
        }
    }

    private static void updateCartQuantity(Scanner scanner) {
        if (cart.isEmpty()) {
            System.out.println("[Info] Your shopping cart is empty.");
            return;
        }
        displayCart();
        System.out.print("Enter Product ID to update: ");
        String productId = scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter New Quantity (0 to remove): ");
        try {
            int newQty = Integer.parseInt(scanner.nextLine().trim());
            cart.updateQuantity(productId, newQty);
            if (newQty <= 0) {
                System.out.println("[Success] Item removed from cart.");
            } else {
                System.out.println("[Success] Quantity updated to " + newQty + ".");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[Error] " + e.getMessage());
        }
    }

    private static void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("\n[Info] Your shopping cart is empty.");
            return;
        }

        List<CartItem> items = cart.getItems(); // Uses ArrayList
        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println(" YOUR SHOPPING CART");
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf(" %-6s | %-30s | %-8s | %-5s | %-10s\n", "ID", "ITEM NAME", "PRICE", "QTY", "TOTAL");
        System.out.println("--------------------------------------------------------------------------");
        for (CartItem item : items) {
            System.out.printf(" %-6s | %-30s | $%7.2f | %5d | $%9.2f\n",
                    item.getProduct().getId(),
                    item.getProduct().getName(),
                    item.getProduct().getPrice(),
                    item.getQuantity(),
                    item.getItemTotal());
        }
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf(" CART SUBTOTAL (%d items): $%8.2f\n", cart.getItemCount(), cart.getSubtotal());
        if (appliedDiscount != null) {
            System.out.printf(" APPLIED DISCOUNT CODE  : %s (%s)\n",
                    appliedDiscount.getCode(), appliedDiscount.getDescription());
        }
        System.out.println("--------------------------------------------------------------------------");
    }

    private static void applyDiscountCode(Scanner scanner) {
        System.out.println("\n--------------------------------------------------------------------------");
        System.out.println(" AVAILABLE PROMO CODES");
        System.out.println("--------------------------------------------------------------------------");
        for (DiscountStrategy d : discountManager.getAllDiscounts()) {
            System.out.printf(" Code: %-10s -> %s\n", d.getCode(), d.getDescription());
        }
        System.out.println("--------------------------------------------------------------------------");
        System.out.print("Enter Promo Code (or type 'CLEAR' to remove applied code): ");
        String code = scanner.nextLine().trim().toUpperCase();

        if ("CLEAR".equals(code)) {
            appliedDiscount = null;
            System.out.println("[Success] Applied discount code cleared.");
            return;
        }

        DiscountStrategy discount = discountManager.getDiscount(code); // HashMap lookup
        if (discount == null) {
            System.out.println("[Error] Invalid discount code.");
        } else {
            appliedDiscount = discount;
            System.out.printf("[Success] Code '%s' applied! %s\n", discount.getCode(), discount.getDescription());
        }
    }

    private static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("\n[Error] Cannot checkout an empty cart. Please add items first.");
            return;
        }

        try {
            Bill bill = billingService.generateBill(cart, appliedDiscount);
            String receiptText = ReceiptFormatter.formatReceipt(bill);
            System.out.println("\n" + receiptText);

            // Reset cart and applied discount after successful checkout
            cart.clear();
            appliedDiscount = null;
            System.out.println("[Info] Transaction completed. Cart has been reset.");
        } catch (Exception e) {
            System.out.println("[Error during checkout] " + e.getMessage());
        }
    }
}
