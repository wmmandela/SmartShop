package com.example.smartstore.utils;

import com.example.smartstore.models.CartItem;
import com.example.smartstore.models.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CartManager {

    private static final Map<String, CartItem> cart = new HashMap<>();

    public static boolean addProduct(Product product, int qty) {
        if (product == null || qty <= 0) return false;

        if (!cart.containsKey(product.id) && cart.size() >= 3) {
            return false;
        }

        CartItem existing = cart.get(product.id);

        if (existing != null) {
            existing.qty += qty;
        } else {
            cart.put(product.id, new CartItem(product.id, product.name, product.price, qty));
        }
        return true;
    }

    public static List<CartItem> getCartItems() {
        return new ArrayList<>(cart.values());
    }

    public static void clearCart() {
        cart.clear();
    }

    public static void removeItem(String productId) {
        cart.remove(productId);
    }

    public static int totalAmount() {
        int total = 0;
        for (CartItem ci : cart.values()) {
            total += ci.lineTotal();
        }
        return total;
    }

    public static boolean isEmpty() {
        return cart.isEmpty();
    }

    // THE REAL SUMMARY (Choice B style)
    public static String getOrderSummary() {
        StringBuilder sb = new StringBuilder();

        for (CartItem item : cart.values()) {
            sb.append(item.name)
                    .append(" x")
                    .append(item.qty)
                    .append(" = KES ")
                    .append(item.lineTotal())
                    .append("\n");
        }

        return sb.toString();
    }
}
