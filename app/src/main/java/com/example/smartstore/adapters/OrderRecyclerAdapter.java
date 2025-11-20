package com.example.smartstore.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartstore.R;
import com.google.firebase.database.DataSnapshot;

import java.util.List;

public class OrderRecyclerAdapter extends RecyclerView.Adapter<OrderRecyclerAdapter.VH> {

    private final Context ctx;
    private List<DataSnapshot> data;

    public OrderRecyclerAdapter(Context ctx, List<DataSnapshot> data) {
        this.ctx = ctx;
        this.data = data;
    }

    public void update(List<DataSnapshot> d) {
        this.data = d;
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.item_order, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH holder, int position) {
        DataSnapshot snap = data.get(position);
        String id = snap.getKey();
        String customer = snap.child("customerName").getValue(String.class);
        Integer total = snap.child("totalAmount").getValue(Integer.class);

        holder.txtOrderId.setText("Order: " + id);
        holder.txtOrderCustomer.setText("Customer: " + customer);
        holder.txtOrderTotal.setText("Total: KES " + (total != null ? total : 0));
    }

    @Override public int getItemCount() { return data == null ? 0 : data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtOrderId, txtOrderCustomer, txtOrderTotal;
        VH(@NonNull View v) {
            super(v);
            txtOrderId = v.findViewById(R.id.txtOrderId);
            txtOrderCustomer = v.findViewById(R.id.txtCustomerName); // Corrected ID
            txtOrderTotal = v.findViewById(R.id.txtOrderTotal);
        }
    }
}
