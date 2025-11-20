package com.example.smartstore.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartstore.R;

public class MainActivity extends AppCompatActivity {

    private Button btnViewProducts, btnCart;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnViewProducts = findViewById(R.id.btnViewProducts);
        btnCart = findViewById(R.id.btnCart);

        btnViewProducts.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ProductListActivity.class)));
        btnCart.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CartActivity.class)));
    }
}
