package com.example.smartstore.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartstore.R;
import com.example.smartstore.models.OrderModel;

import java.util.List;

public class AdminOrderAdapter extends RecyclerView.Adapter<AdminOrderAdapter.VH> {

    Context ctx;
    List<OrderModel> list;

    public AdminOrderAdapter(Context ctx, List<OrderModel> list) {
        this.ctx = ctx;
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.item_order, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        OrderModel o = list.get(pos);

        h.txtOrderId.setText("Order ID: " + o.getOrderId());
        h.txtCustomer.setText("Customer: " + o.getCustomerName());
        h.txtTotal.setText("Total: KES " + o.getTotalAmount());
        h.txtAddress.setText("Address: " + o.getDeliveryAddress());
        h.txtMpesa.setText("Mpesa Code: " + o.getMpesaCode());
        h.txtStatus.setText("Status: " + o.getStatus());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtOrderId, txtCustomer, txtTotal, txtAddress, txtMpesa, txtStatus;

        public VH(@NonNull View v) {
            super(v);
            txtOrderId = v.findViewById(R.id.txtOrderId);
            txtCustomer = v.findViewById(R.id.txtCustomerName);
            txtTotal = v.findViewById(R.id.txtOrderTotal);
            txtAddress = v.findViewById(R.id.txtOrderAddress);
            txtMpesa = v.findViewById(R.id.txtOrderMpesa);
            txtStatus = v.findViewById(R.id.txtOrderStatus);
        }
    }
}
