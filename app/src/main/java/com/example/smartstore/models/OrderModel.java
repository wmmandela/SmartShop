package com.example.smartstore.models;

public class OrderModel {

    public String orderId, userId, summary, deliveryAddress, mpesaCode, mpesaReceipt, status, customerName;
    public int totalAmount;

    public OrderModel() {}

    public OrderModel(String orderId, String userId, String summary, int totalAmount,
                      String deliveryAddress, String mpesaCode, String mpesaReceipt, String status, String customerName) {
        this.orderId = orderId;
        this.userId = userId;
        this.summary = summary;
        this.totalAmount = totalAmount;
        this.deliveryAddress = deliveryAddress;
        this.mpesaCode = mpesaCode;
        this.mpesaReceipt = mpesaReceipt;
        this.status = status;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getUserId() {
        return userId;
    }

    public String getSummary() {
        return summary;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getMpesaCode() {
        return mpesaCode;
    }

    public String getMpesaReceipt() {
        return mpesaReceipt;
    }

    public String getStatus() {
        return status;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getTotalAmount() {
        return totalAmount;
    }
}
