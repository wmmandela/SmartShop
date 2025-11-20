package com.example.smartstore.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartstore.R;
import com.example.smartstore.models.CartItem;
import com.example.smartstore.utils.CartManager;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerCart;
    private EditText edtAddress;
    private Button btnPlaceOrder;

    private DatabaseReference ordersRef;
    private FirebaseAuth mAuth;

    List<CartItem> cartItems;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerCart = findViewById(R.id.recyclerCart);
        edtAddress = findViewById(R.id.edtAddress);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        recyclerCart.setLayoutManager(new LinearLayoutManager(this));

        // get cart items
        cartItems = CartManager.getCartItems();

        // display cart items using reused item layout
        CartDisplayAdapter displayAdapter = new CartDisplayAdapter(cartItems);
        recyclerCart.setAdapter(displayAdapter);

        mAuth = FirebaseAuth.getInstance();
        ordersRef = FirebaseDatabase.getInstance().getReference("Orders");

        // Place order → go to CheckoutActivity
        btnPlaceOrder.setOnClickListener(v -> {
            String address = edtAddress.getText().toString().trim();

            if (address.isEmpty()) {
                edtAddress.setError("Enter delivery address");
                return;
            }

            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // Launch checkout
            CheckoutActivity.start(this, cartItems, address);
        });
    }

    // -------------------------------------
    // Adapter class for displaying cart items
    // -------------------------------------
    private static class CartDisplayAdapter extends RecyclerView.Adapter<CartDisplayAdapter.VH> {

        private final List<CartItem> data;

        CartDisplayAdapter(List<CartItem> data) {
            this.data = data;
        }

        @Override
        public VH onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View v = android.view.LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_product, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(VH holder, int position) {
            CartItem ci = data.get(position);

            holder.txtName.setText(ci.name + "  x" + ci.qty);
            holder.txtPrice.setText("KES " + ci.lineTotal());

            // hide Add button because this is cart view
            holder.btnAdd.setVisibility(android.view.View.GONE);
        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        static class VH extends RecyclerView.ViewHolder {
            android.widget.TextView txtName, txtPrice;
            android.widget.Button btnAdd;

            VH(android.view.View v) {
                super(v);

                txtName = v.findViewById(R.id.txtProductName);
                txtPrice = v.findViewById(R.id.txtProductPrice);
                btnAdd = v.findViewById(R.id.btnAddToCart);
            }
        }
    }
}
