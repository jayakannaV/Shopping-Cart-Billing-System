package com.shopping.util;

import com.shopping.model.Bill;
import com.shopping.model.BillItem;

import java.time.format.DateTimeFormatter;

/**
 * Utility for formatting itemized Bill receipts into readable terminal text tables.
 */
public class ReceiptFormatter {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String formatReceipt(Bill bill) {
        StringBuilder sb = new StringBuilder();
        String border = "==========================================================================";
        String lineDivider = "--------------------------------------------------------------------------";

        sb.append(border).append("\n");
        sb.append("                       OFFICIAL INVOICE / RECEIPT                         \n");
        sb.append(border).append("\n");
        sb.append(String.format(" Receipt ID : %-30s Date: %s\n", bill.getBillId(), bill.getTimestamp().format(DATE_FORMATTER)));
        sb.append(lineDivider).append("\n");
        sb.append(String.format(" %-6s | %-28s | %-8s | %-8s | %-10s\n", "ID", "ITEM NAME", "PRICE", "QTY", "TOTAL"));
        sb.append(lineDivider).append("\n");

        for (BillItem item : bill.getItems()) {
            sb.append(String.format(" %-6s | %-28s | $%7.2f | %8d | $%9.2f\n",
                    item.getProductId(),
                    truncate(item.getProductName(), 28),
                    item.getUnitPrice(),
                    item.getQuantity(),
                    item.getTotalPrice()));
        }

        sb.append(lineDivider).append("\n");
        sb.append(String.format(" Subtotal                                                     : $%9.2f\n", bill.getSubtotal()));
        
        if (bill.getDiscountAmount() > 0) {
            sb.append(String.format(" Discount Applied [%-10s]                              : -$%8.2f\n",
                    bill.getDiscountCode(), bill.getDiscountAmount()));
            sb.append(String.format("   (%s)\n", bill.getDiscountDescription()));
        } else {
            sb.append(" Discount Applied                                              : -$0.00\n");
        }

        sb.append(String.format(" Tax (%-4.1f%%)                                                 : +$%8.2f\n",
                bill.getTaxRate(), bill.getTaxAmount()));
        sb.append(border).append("\n");
        sb.append(String.format(" GRAND TOTAL                                                   : $%9.2f\n", bill.getGrandTotal()));
        sb.append(border).append("\n");
        sb.append("                  Thank you for shopping with us!                         \n");
        sb.append(border).append("\n");

        return sb.toString();
    }

    private static String truncate(String text, int maxLength) {
        if (text == null) return "";
        return text.length() <= maxLength ? text : text.substring(0, maxLength - 3) + "...";
    }
}
