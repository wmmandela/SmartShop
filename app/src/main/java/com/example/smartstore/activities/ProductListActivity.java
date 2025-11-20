package com.example.smartstore.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartstore.R;
import com.example.smartstore.adapters.ProductAdapter;
import com.example.smartstore.models.Product;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProductListActivity extends AppCompatActivity {

    private RecyclerView recyclerProducts;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private DatabaseReference productsRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        recyclerProducts = findViewById(R.id.recyclerProducts);
        recyclerProducts.setLayoutManager(new LinearLayoutManager(this));

        productList = new ArrayList<>();
        productAdapter = new ProductAdapter(this, productList,
                (product, qty, success) -> {
                    // optional callback for UI update
                });

        recyclerProducts.setAdapter(productAdapter);

        productsRef = FirebaseDatabase.getInstance().getReference("Products");

        productsRef.addListenerForSingleValueEvent(new com.google.firebase.database.ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (!snapshot.exists() || snapshot.getChildrenCount() == 0) {

                    // Seed 25 products
                    HashMap<String, Object> seed = new HashMap<>();
                    seed.put("p1", new Product("p1", "Pen", 50));
                    seed.put("p2", new Product("p2", "Phone", 25000));
                    seed.put("p3", new Product("p3", "Watch", 1800));
                    seed.put("p4", new Product("p4", "Laptop", 65000));
                    seed.put("p5", new Product("p5", "Charger", 800));
                    seed.put("p6", new Product("p6", "Earphones", 700));
                    seed.put("p7", new Product("p7", "Backpack", 1200));
                    seed.put("p8", new Product("p8", "USB Cable", 300));
                    seed.put("p9", new Product("p9", "Smart TV", 42000));
                    seed.put("p10", new Product("p10", "Shoes", 2500));
                    seed.put("p11", new Product("p11", "Jacket", 3500));
                    seed.put("p12", new Product("p12", "T-shirt", 800));
                    seed.put("p13", new Product("p13", "Cap", 400));
                    seed.put("p14", new Product("p14", "Headphones", 3500));
                    seed.put("p15", new Product("p15", "Bluetooth Speaker", 2800));
                    seed.put("p16", new Product("p16", "Keyboard", 1500));
                    seed.put("p17", new Product("p17", "Mouse", 900));
                    seed.put("p18", new Product("p18", "Water Bottle", 300));
                    seed.put("p19", new Product("p19", "Notebook", 100));
                    seed.put("p20", new Product("p20", "Desk Lamp", 1600));
                    seed.put("p21", new Product("p21", "Power Bank", 2200));
                    seed.put("p22", new Product("p22", "Flash Drive", 700));
                    seed.put("p23", new Product("p23", "Extension Cable", 950));
                    seed.put("p24", new Product("p24", "Router", 3800));
                    seed.put("p25", new Product("p25", "Iron Box", 2600));

                    productsRef.updateChildren(seed).addOnCompleteListener(t -> loadProducts());
                } else {
                    loadProducts();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProductListActivity.this,
                        "Failed to load products", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadProducts() {
        productsRef.addValueEventListener(new com.google.firebase.database.ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                productList.clear();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Product p = ds.getValue(Product.class);
                    productList.add(p);
                }
                productAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}

