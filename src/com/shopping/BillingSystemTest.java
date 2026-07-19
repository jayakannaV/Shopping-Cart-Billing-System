package com.shopping;

import com.shopping.discount.DiscountManager;
import com.shopping.discount.FlatDiscount;
import com.shopping.discount.PercentageDiscount;
import com.shopping.model.Bill;
import com.shopping.model.Product;
import com.shopping.service.BillingService;
import com.shopping.service.ProductCatalog;
import com.shopping.service.ShoppingCart;
import com.shopping.util.ReceiptFormatter;

/**
 * Automated Verification Suite for Shopping Cart & Billing System.
 */
public class BillingSystemTest {

    public static void main(String[] args) {
        System.out.println("Starting Automated Tests for Shopping Cart & Billing System...");

        testProductCatalog();
        testShoppingCartOperations();
        testDiscountStrategies();
        testBillingServiceAndReceipt();

        System.out.println("\n✅ ALL TESTS PASSED SUCCESSFULLY!");
    }

    private static void testProductCatalog() {
        System.out.print("Testing ProductCatalog (HashMap & ArrayList)... ");
        ProductCatalog catalog = new ProductCatalog();
        Product p1 = new Product("P101", "Mouse", 25.0, "Electronics");
        Product p2 = new Product("P102", "Keyboard", 75.0, "Electronics");

        catalog.addProduct(p1);
        catalog.addProduct(p2);

        assert catalog.getProductCount() == 2 : "Catalog count should be 2";
        assert catalog.getProduct("P101").getPrice() == 25.0 : "P101 price should be 25.0";
        assert catalog.getAllProducts().size() == 2 : "ArrayList of all products should have size 2";
        assert catalog.hasProduct("p102") : "Product lookup should be case-insensitive";
        System.out.println("PASSED.");
    }

    private static void testShoppingCartOperations() {
        System.out.print("Testing ShoppingCart (HashMap & ArrayList)... ");
        Product p1 = new Product("P101", "Mouse", 20.0, "Electronics");
        Product p2 = new Product("P102", "Keyboard", 80.0, "Electronics");

        ShoppingCart cart = new ShoppingCart();
        cart.addItem(p1, 2); // 2 x $20 = $40
        cart.addItem(p2, 1); // 1 x $80 = $80

        assert cart.getItems().size() == 2 : "Cart should contain 2 unique items";
        assert cart.getItemCount() == 3 : "Total item quantity should be 3";
        assert cart.getSubtotal() == 120.0 : "Subtotal should be 120.0";

        // Increment quantity of existing item
        cart.addItem(p1, 1); // Now 3 x $20 = $60
        assert cart.getSubtotal() == 140.0 : "Subtotal should update to 140.0";

        // Update quantity
        cart.updateQuantity("P102", 2); // Now 2 x $80 = $160
        assert cart.getSubtotal() == 220.0 : "Subtotal should be 220.0 (3x20 + 2x80)";

        // Remove item
        cart.removeItem("P101");
        assert cart.getItems().size() == 1 : "Cart should have 1 item left";
        assert cart.getSubtotal() == 160.0 : "Subtotal should be 160.0";

        cart.clear();
        assert cart.isEmpty() : "Cart should be empty after clear";
        System.out.println("PASSED.");
    }

    private static void testDiscountStrategies() {
        System.out.print("Testing Discount Strategies... ");
        DiscountManager discountManager = new DiscountManager();
        PercentageDiscount pct10 = new PercentageDiscount("SAVE10", 10.0, 100.0, "10% off over $100");
        FlatDiscount flat20 = new FlatDiscount("FLAT20", 20.0, 50.0, "$20 off over $50");

        discountManager.registerDiscount(pct10);
        discountManager.registerDiscount(flat20);

        assert discountManager.hasDiscount("save10") : "Discount code lookup should be case-insensitive";

        // Test percentage discount calculation
        assert !pct10.isApplicable(80.0) : "10% off should not apply below $100";
        assert pct10.isApplicable(150.0) : "10% off should apply for $150 subtotal";
        assert pct10.calculateDiscount(150.0) == 15.0 : "10% of $150 should be $15.0";

        // Test flat discount calculation
        assert flat20.isApplicable(60.0) : "$20 off should apply for $60 subtotal";
        assert flat20.calculateDiscount(60.0) == 20.0 : "Discount should be $20.0";
        System.out.println("PASSED.");
    }

    private static void testBillingServiceAndReceipt() {
        System.out.print("Testing BillingService & Invoice Generation... ");
        Product p1 = new Product("P101", "Monitor 27\"", 200.0, "Electronics");
        Product p2 = new Product("P102", "HD WebCam", 50.0, "Electronics");

        ShoppingCart cart = new ShoppingCart();
        cart.addItem(p1, 1);
        cart.addItem(p2, 2); // Subtotal = $200 + $100 = $300.0

        PercentageDiscount discount = new PercentageDiscount("SAVE10", 10.0, 100.0, "10% off");
        BillingService billingService = new BillingService(10.0); // 10% tax rate

        Bill bill = billingService.generateBill(cart, discount);

        assert bill.getSubtotal() == 300.0 : "Subtotal should be $300.0";
        assert bill.getDiscountAmount() == 30.0 : "10% discount on $300 should be $30.0";
        // Taxable amount = $300 - $30 = $270. 10% tax on $270 = $27.0
        assert bill.getTaxAmount() == 27.0 : "10% tax on $270 should be $27.0";
        assert bill.getGrandTotal() == 297.0 : "Grand total should be $270 + $27 = $297.0";

        String receipt = ReceiptFormatter.formatReceipt(bill);
        assert receipt.contains("OFFICIAL INVOICE / RECEIPT") : "Receipt text should contain title header";
        assert receipt.contains("INV-") : "Receipt should contain invoice ID";
        System.out.println("PASSED.");
    }
}
