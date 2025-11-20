package com.example.smartstore.models;

public class Product {
    public String id, name;
    public int price;

    public Product() {} // Required for Firebase

    public Product(String id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

