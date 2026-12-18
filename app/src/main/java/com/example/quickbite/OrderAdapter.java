package com.example.quickbite;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DatabaseReference;
import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<OrderModel> orderList;
    private DatabaseReference databaseOrders;

    public OrderAdapter(Context context, List<OrderModel> orderList, DatabaseReference databaseOrders) {
        this.context = context;
        this.orderList = orderList;
        this.databaseOrders = databaseOrders;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        OrderModel order = orderList.get(position);
        holder.tvItemMenu.setText(order.getFoodMenu() + " (x" + order.getQuantity() + ")");
        holder.tvItemCustomer.setText("Customer: " + order.getCustomerName());
        holder.tvItemDetails.setText(order.getDiningOption() + " | Notes: " + order.getExtraNotes());

        holder.btnDelete.setOnClickListener(v -> {
            if (order.getOrderId() != null) {
                databaseOrders.child(order.getOrderId()).removeValue()
                        .addOnSuccessListener(aVoid -> Toast.makeText(context, "Order deleted!", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e -> Toast.makeText(context, "Delete failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        holder.btnEdit.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Edit Order Notes");

            final EditText input = new EditText(context);
            input.setText(order.getExtraNotes());
            builder.setView(input);

            builder.setPositiveButton("Save", (dialog, which) -> {
                String newNote = input.getText().toString().trim();
                if (order.getOrderId() != null) {
                    order.setExtraNotes(newNote.isEmpty() ? "Standard" : newNote);
                    databaseOrders.child(order.getOrderId()).setValue(order)
                            .addOnSuccessListener(aVoid -> Toast.makeText(context, "Order updated!", Toast.LENGTH_SHORT).show());
                }
            });
            builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());
            builder.show();
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemMenu, tvItemCustomer, tvItemDetails;
        Button btnEdit, btnDelete;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemMenu = itemView.findViewById(R.id.tvItemMenu);
            tvItemCustomer = itemView.findViewById(R.id.tvItemCustomer);
            tvItemDetails = itemView.findViewById(R.id.tvItemDetails);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}