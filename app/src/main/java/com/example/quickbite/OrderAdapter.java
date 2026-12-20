package com.example.quickbite;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    public interface OnOrderActionListener {
        void onEdit(OrderModel order);
        void onDelete(OrderModel order);
    }

    private final List<OrderModel> orderList;
    private final OnOrderActionListener listener;

    public OrderAdapter(List<OrderModel> orderList, OnOrderActionListener listener) {
        this.orderList = orderList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        OrderModel order = orderList.get(position);

        holder.tvOrderMenu.setText(order.getFoodMenu());
        holder.tvOrderCustomer.setText("Customer: " + order.getCustomerName());
        holder.tvOrderDetails.setText(
                order.getDiningOption() + " • Quantity: " + order.getQuantity()
        );
        holder.tvOrderNotes.setText("Notes: " + order.getExtraNotes());

        holder.btnEditOrder.setOnClickListener(v -> listener.onEdit(order));

        holder.btnDeleteOrder.setOnClickListener(v ->
                new AlertDialog.Builder(v.getContext())
                        .setTitle("Delete Order")
                        .setMessage("Are you sure you want to delete this order?")
                        .setNegativeButton("Cancel", null)
                        .setPositiveButton("Delete",
                                (dialog, which) -> listener.onDelete(order))
                        .show()
        );
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {

        TextView tvOrderMenu, tvOrderCustomer, tvOrderDetails, tvOrderNotes;
        Button btnEditOrder, btnDeleteOrder;

        OrderViewHolder(@NonNull View itemView) {
            super(itemView);

            tvOrderMenu = itemView.findViewById(R.id.tvOrderMenu);
            tvOrderCustomer = itemView.findViewById(R.id.tvOrderCustomer);
            tvOrderDetails = itemView.findViewById(R.id.tvOrderDetails);
            tvOrderNotes = itemView.findViewById(R.id.tvOrderNotes);
            btnEditOrder = itemView.findViewById(R.id.btnEditOrder);
            btnDeleteOrder = itemView.findViewById(R.id.btnDeleteOrder);
        }
    }
}