package com.example.quickbite;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;
import java.util.List;

public class ListActivity extends AppCompatActivity {

    private RecyclerView rvOrders;
    private Button btnBackToOrder;
    private OrderAdapter orderAdapter;
    private List<OrderModel> orderList;
    private DatabaseReference databaseOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        rvOrders = findViewById(R.id.rvOrders);
        btnBackToOrder = findViewById(R.id.btnBackToOrder);

        rvOrders.setLayoutManager(new LinearLayoutManager(this));
        orderList = new ArrayList<>();
        databaseOrders = FirebaseDatabase.getInstance("https://quickbite-abdf3-default-rtdb.asia-southeast1.firebasedatabase.app").getReference("orders");

        orderAdapter = new OrderAdapter(this, orderList, databaseOrders);
        rvOrders.setAdapter(orderAdapter);

        databaseOrders.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                orderList.clear();
                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    OrderModel order = postSnapshot.getValue(OrderModel.class);
                    if (order != null) {
                        orderList.add(order);
                    }
                }
                orderAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ListActivity.this, "Failed to load data: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        btnBackToOrder.setOnClickListener(v -> finish());
    }
}