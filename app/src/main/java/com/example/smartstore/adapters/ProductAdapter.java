package com.example.smartstore.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartstore.R;
import com.example.smartstore.models.Product;
import com.example.smartstore.utils.CartManager;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    public interface OnAddCallback {
        void onAdded(Product product, int qty, boolean success);
    }

    private Context context;
    private List<Product> productList;
    private OnAddCallback callback;

    public ProductAdapter(Context context, List<Product> productList, OnAddCallback callback) {
        this.context = context;
        this.productList = productList;
        this.callback = callback;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product p = productList.get(position);
        holder.txtName.setText(p.name);
        holder.txtPrice.setText("KES " + p.price);
        holder.btnAdd.setOnClickListener(v -> {
            // Ask quantity
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Quantity");
            final EditText input = new EditText(context);
            input.setInputType(InputType.TYPE_CLASS_NUMBER);
            input.setHint("Enter quantity (1-10)");
            builder.setView(input);
            builder.setPositiveButton("Add", (dialog, which) -> {
                String s = input.getText().toString().trim();
                int qty = 1;
                try { qty = Integer.parseInt(s); } catch (Exception ignored) {}
                if (qty <= 0) qty = 1;
                boolean added = CartManager.addProduct(p, qty);
                if (!added) {
                    Toast.makeText(context, "Cannot add more than 3 different products", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context, p.name + " x" + qty + " added to cart", Toast.LENGTH_SHORT).show();
                }
                if (callback != null) callback.onAdded(p, qty, added);
            });
            builder.setNegativeButton("Cancel", null);
            builder.show();
        });
    }

    @Override
    public int getItemCount() { return productList.size(); }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtPrice;
        ImageView imgProduct;
        Button btnAdd;
        public ProductViewHolder(@NonNull View v) {
            super(v);
            txtName = v.findViewById(R.id.txtProductName);
            txtPrice = v.findViewById(R.id.txtProductPrice);
            imgProduct = v.findViewById(R.id.imgProduct);
            btnAdd = v.findViewById(R.id.btnAddToCart);
        }
    }
}
