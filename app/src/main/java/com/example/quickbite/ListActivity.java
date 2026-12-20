package com.example.quickbite;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.ArrayList;
import java.util.List;

public class ListActivity extends AppCompatActivity {

    private RecyclerView rvOrders;
    private LinearLayout emptyState;
    private OrderAdapter adapter;
    private List<OrderModel> orderList;

    private FirebaseFirestore db;
    private ListenerRegistration ordersListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        rvOrders = findViewById(R.id.rvOrders);
        emptyState = findViewById(R.id.emptyState);

        db = FirebaseFirestore.getInstance();

        orderList = new ArrayList<>();

        adapter = new OrderAdapter(
                orderList,
                new OrderAdapter.OnOrderActionListener() {

                    @Override
                    public void onEdit(OrderModel order) {

                        Intent intent = new Intent(
                                ListActivity.this,
                                OrderActivity.class
                        );

                        intent.putExtra("orderId", order.getOrderId());
                        intent.putExtra("customerName", order.getCustomerName());
                        intent.putExtra("foodMenu", order.getFoodMenu());
                        intent.putExtra("diningOption", order.getDiningOption());
                        intent.putExtra("extraNotes", order.getExtraNotes());
                        intent.putExtra("quantity", order.getQuantity());

                        startActivity(intent);
                    }

                    @Override
                    public void onDelete(OrderModel order) {

                        if (order.getOrderId() == null) {
                            return;
                        }

                        db.collection("orders")
                                .document(order.getOrderId())
                                .delete()
                                .addOnSuccessListener(unused ->
                                        Toast.makeText(
                                                ListActivity.this,
                                                "Order deleted",
                                                Toast.LENGTH_SHORT
                                        ).show()
                                )
                                .addOnFailureListener(e ->
                                        Toast.makeText(
                                                ListActivity.this,
                                                "Failed to delete: " + e.getMessage(),
                                                Toast.LENGTH_LONG
                                        ).show()
                                );
                    }
                }
        );

        rvOrders.setLayoutManager(new LinearLayoutManager(this));
        rvOrders.setAdapter(adapter);
    }

    @Override
    protected void onStart() {
        super.onStart();
        loadOrders();
    }

    private void loadOrders() {

        ordersListener = db.collection("orders")
                .addSnapshotListener((snapshots, error) -> {

                    if (error != null) {
                        Toast.makeText(
                                ListActivity.this,
                                "Failed to load orders: " + error.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                        return;
                    }

                    if (snapshots == null) {
                        return;
                    }

                    orderList.clear();

                    for (DocumentSnapshot document : snapshots.getDocuments()) {

                        OrderModel order = document.toObject(OrderModel.class);

                        if (order != null) {
                            if (order.getOrderId() == null) {
                                order.setOrderId(document.getId());
                            }

                            orderList.add(order);
                        }
                    }

                    adapter.notifyDataSetChanged();

                    if (orderList.isEmpty()) {
                        emptyState.setVisibility(View.VISIBLE);
                        rvOrders.setVisibility(View.GONE);
                    } else {
                        emptyState.setVisibility(View.GONE);
                        rvOrders.setVisibility(View.VISIBLE);
                    }
                });
    }

    @Override
    protected void onStop() {
        super.onStop();

        if (ordersListener != null) {
            ordersListener.remove();
            ordersListener = null;
        }
    }
}
