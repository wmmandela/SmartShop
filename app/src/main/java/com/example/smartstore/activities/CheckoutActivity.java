package com.example.smartstore.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartstore.R;
import com.example.smartstore.models.CartItem;
import com.example.smartstore.utils.CartManager;
import com.example.smartstore.utils.MpesaSimulator;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CheckoutActivity extends AppCompatActivity {

    TextView orderSummary, paymentStatus;
    EditText deliveryAddress;
    Button payNowBtn, showReceiptBtn;

    DatabaseReference ordersRef;
    FirebaseAuth mAuth;

    String generatedMpesaCode = "";
    int totalAmount = 0;
    String summary = "";
    List<CartItem> cartList = new ArrayList<>();

    public static void start(CartActivity activity, List<CartItem> cartItems, String address) {
        Intent intent = new Intent(activity, CheckoutActivity.class);
        intent.putExtra("address", address);
        intent.putExtra("cartItems", new ArrayList<>(cartItems));
        activity.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        orderSummary = findViewById(R.id.orderSummary);
        paymentStatus = findViewById(R.id.paymentStatus);
        deliveryAddress = findViewById(R.id.deliveryAddress);
        payNowBtn = findViewById(R.id.btnConfirmPayment);
        showReceiptBtn = findViewById(R.id.btnShowReceipt);

        showReceiptBtn.setEnabled(false);

        mAuth = FirebaseAuth.getInstance();
        ordersRef = FirebaseDatabase.getInstance().getReference("Orders");

        String address = getIntent().getStringExtra("address");
        if (address != null) deliveryAddress.setText(address);

        List<CartItem> passed = (List<CartItem>) getIntent().getSerializableExtra("cartItems");
        if (passed != null) cartList = passed;
        else cartList = CartManager.getCartItems();

        buildSummary();

        payNowBtn.setOnClickListener(v -> requestMpesaPin());

        showReceiptBtn.setOnClickListener(v -> {
            if (generatedMpesaCode.isEmpty()) {
                Toast.makeText(this, "No receipt available.", Toast.LENGTH_SHORT).show();
            } else {
                showReceiptDialog();
            }
        });
    }

    private void buildSummary() {
        StringBuilder sb = new StringBuilder();
        totalAmount = 0;
        for (CartItem c : cartList) {
            sb.append(c.name).append(" x").append(c.qty).append(" = KES ").append(c.lineTotal()).append("\n");
            totalAmount += c.lineTotal();
        }
        summary = sb.toString();
        orderSummary.setText(summary + "\nTotal: KES " + totalAmount);
    }

    private void requestMpesaPin() {
        final EditText pinInput = new EditText(this);
        pinInput.setHint("Enter Mpesa PIN");
        pinInput.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_VARIATION_PASSWORD);

        new AlertDialog.Builder(this)
                .setTitle("Mpesa Payment")
                .setMessage("Enter Mpesa PIN to continue payment")
                .setView(pinInput)
                .setPositiveButton("Proceed", (dialog, which) -> {
                    String pin = pinInput.getText().toString().trim();
                    if (pin.length() < 4) {
                        Toast.makeText(this, "Invalid PIN", Toast.LENGTH_SHORT).show();
                    } else {
                        confirmMpesaPayment();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void confirmMpesaPayment() {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Payment")
                .setMessage("Send KES " + totalAmount + " to K-DEV?")
                .setPositiveButton("YES", (dialog, which) -> processMpesaPayment())
                .setNegativeButton("NO", (dialog, which) -> paymentStatus.setText("Payment Cancelled"))
                .show();
    }

    private void processMpesaPayment() {
        generatedMpesaCode = MpesaSimulator.generateMpesaCode();
        paymentStatus.setText("Payment Successful!");
        String receiptText = generatedMpesaCode + " Confirmed\nKsh " + totalAmount + " sent to K-DEV.";
        saveOrderToDatabase(receiptText);
        showReceiptBtn.setEnabled(true);
        CartManager.clearCart();
    }

    private void saveOrderToDatabase(String receipt) {
        String orderId = ordersRef.push().getKey();
        String userId = (mAuth.getCurrentUser() != null) ? mAuth.getCurrentUser().getUid() : "unknown";
        String userEmail = (mAuth.getCurrentUser() != null && mAuth.getCurrentUser().getEmail() != null)
                ? mAuth.getCurrentUser().getEmail() : "unknown";

        HashMap<String, Object> orderMap = new HashMap<>();
        orderMap.put("orderId", orderId);
        orderMap.put("userId", userId);
        orderMap.put("customerName", userEmail);
        orderMap.put("summary", summary);
        orderMap.put("totalAmount", totalAmount);
        orderMap.put("deliveryAddress", deliveryAddress.getText().toString().trim());
        orderMap.put("mpesaReceipt", receipt);
        orderMap.put("mpesaCode", generatedMpesaCode);
        orderMap.put("status", "Paid");

        if (orderId != null) {
            ordersRef.child(orderId).setValue(orderMap);
        }
    }

    private void showReceiptDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Payment Receipt")
                .setMessage(generatedMpesaCode + "\nKsh " + totalAmount + " sent to K-DEV.")
                .setPositiveButton("OK", null)
                .show();
    }
}
