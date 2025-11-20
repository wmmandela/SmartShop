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

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<OrderModel> orderList;

    public OrderAdapter(Context context, List<OrderModel> orderList){
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position){
        OrderModel order = orderList.get(position);

        holder.txtOrderId.setText("Order ID: " + order.getOrderId());
        holder.txtCustomer.setText("Customer: " + order.getCustomerName());
        holder.txtTotal.setText("Total: KES " + order.getTotalAmount());
        holder.txtAddress.setText("Address: " + order.getDeliveryAddress());
        holder.txtMpesa.setText("Mpesa Code: " + order.getMpesaCode());
        holder.txtStatus.setText("Status: " + order.getStatus());
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView txtOrderId, txtCustomer, txtTotal, txtAddress, txtMpesa, txtStatus;

        public OrderViewHolder(@NonNull View itemView){
            super(itemView);
            txtOrderId = itemView.findViewById(R.id.txtOrderId);
            txtCustomer = itemView.findViewById(R.id.txtCustomerName);
            txtTotal = itemView.findViewById(R.id.txtOrderTotal);
            txtAddress = itemView.findViewById(R.id.txtOrderAddress);
            txtMpesa = itemView.findViewById(R.id.txtOrderMpesa);
            txtStatus = itemView.findViewById(R.id.txtOrderStatus);
        }
    }
}
