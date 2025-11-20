package com.example.smartstore.models;

import java.io.Serializable;

public class CartItem implements Serializable {
    public String productId;
    public String name;
    public int price;
    public int qty;

    public CartItem() {}

    public CartItem(String productId, String name, int price, int qty) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    public int lineTotal() {
        return price * qty;
    }
}

