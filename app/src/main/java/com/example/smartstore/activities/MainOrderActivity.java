package com.example.smartstore.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartstore.R;
import com.example.smartstore.adapters.OrderRecyclerAdapter;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MainOrderActivity extends AppCompatActivity {

    private RecyclerView recyclerOrderList;
    private OrderRecyclerAdapter adapter;
    private List<DataSnapshot> snapshots = new ArrayList<>();
    private DatabaseReference ordersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_order);

        recyclerOrderList = findViewById(R.id.recyclerOrderList);
        recyclerOrderList.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrderRecyclerAdapter(this, new ArrayList<>());
        recyclerOrderList.setAdapter(adapter);

        ordersRef = FirebaseDatabase.getInstance().getReference("Orders");
        ordersRef.addValueEventListener(new ValueEventListener() {
            @Override public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<DataSnapshot> list = new ArrayList<>();
                for (DataSnapshot ds : snapshot.getChildren()) list.add(ds);
                adapter.update(list);
            }
            @Override public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainOrderActivity.this, "Failed to load orders", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
