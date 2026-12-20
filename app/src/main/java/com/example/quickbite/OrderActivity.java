package com.example.quickbite;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

public class OrderActivity extends AppCompatActivity {

    EditText etCustomerName, etOrderNotes;
    Spinner spinnerMenu;
    RadioGroup rgPortion;
    CheckBox cbExtraCheese;
    SeekBar seekBarQuantity;
    TextView tvQuantity;
    Button btnPlaceOrder;

    FirebaseFirestore db;

    String editingOrderId = null;

    String[] menuItems = {
            "Chicken Burger",
            "Beef Burger",
            "French Fries",
            "Chicken Rice",
            "Fried Chicken",
            "Iced Tea"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        etCustomerName = findViewById(R.id.etCustomerName);
        etOrderNotes = findViewById(R.id.etOrderNotes);
        spinnerMenu = findViewById(R.id.spinnerMenu);
        rgPortion = findViewById(R.id.rgPortion);
        cbExtraCheese = findViewById(R.id.cbExtraCheese);
        seekBarQuantity = findViewById(R.id.seekBarQuantity);
        tvQuantity = findViewById(R.id.tvQuantity);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        db = FirebaseFirestore.getInstance();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                menuItems
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerMenu.setAdapter(adapter);

        seekBarQuantity.setProgress(0);
        tvQuantity.setText("1 item");

        seekBarQuantity.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser
                    ) {
                        tvQuantity.setText((progress + 1) + " item(s)");
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {}

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {}
                }
        );

        loadOrderForEditing();

        btnPlaceOrder.setOnClickListener(v -> saveOrder());
    }

    private void loadOrderForEditing() {

        Intent intent = getIntent();

        editingOrderId = intent.getStringExtra("orderId");

        if (editingOrderId == null) {
            btnPlaceOrder.setText("Place Order");
            return;
        }

        btnPlaceOrder.setText("Update Order");

        String customerName = intent.getStringExtra("customerName");
        String foodMenu = intent.getStringExtra("foodMenu");
        String portion = intent.getStringExtra("diningOption");
        String extraNotes = intent.getStringExtra("extraNotes");
        int quantity = intent.getIntExtra("quantity", 1);

        etCustomerName.setText(customerName);

        for (int i = 0; i < menuItems.length; i++) {
            if (menuItems[i].equals(foodMenu)) {
                spinnerMenu.setSelection(i);
                break;
            }
        }

        if ("Large".equalsIgnoreCase(portion)) {
            rgPortion.check(R.id.rbLarge);
        } else {
            rgPortion.check(R.id.rbRegular);
        }

        if (extraNotes != null) {

            cbExtraCheese.setChecked(
                    extraNotes.contains("Extra Cheese: Yes")
            );

            String notes = "";

            if (extraNotes.contains("Notes: ")) {
                notes = extraNotes.substring(
                        extraNotes.indexOf("Notes: ") + 7
                );

                if (notes.equals("None")) {
                    notes = "";
                }
            }

            etOrderNotes.setText(notes);
        }

        int progress = Math.max(0, Math.min(quantity - 1, 9));
        seekBarQuantity.setProgress(progress);
        tvQuantity.setText(quantity + " item(s)");
    }

    private void saveOrder() {

        String customerName = etCustomerName.getText().toString().trim();

        if (customerName.isEmpty()) {
            etCustomerName.setError("Please enter your name");
            etCustomerName.requestFocus();
            return;
        }

        String selectedMenu = spinnerMenu.getSelectedItem().toString();

        String portion = rgPortion.getCheckedRadioButtonId() == R.id.rbLarge
                ? "Large" : "Regular";

        boolean extraCheese = cbExtraCheese.isChecked();

        int quantity = seekBarQuantity.getProgress() + 1;

        String notes = etOrderNotes.getText().toString().trim();

        String extraNotes = "Portion: " + portion
                + "\nExtra Cheese: " + (extraCheese ? "Yes" : "No")
                + "\nNotes: " + (notes.isEmpty() ? "None" : notes);

        String orderId = editingOrderId;

        if (orderId == null) {
            orderId = db.collection("orders").document().getId();
        }

        OrderModel order = new OrderModel(
                orderId,
                customerName,
                selectedMenu,
                portion,
                extraNotes,
                quantity
        );

        btnPlaceOrder.setEnabled(false);
        btnPlaceOrder.setText(
                editingOrderId == null ? "Placing Order..." : "Updating Order..."
        );

        db.collection("orders")
                .document(orderId)
                .set(order)
                .addOnSuccessListener(unused -> {

                    String message = editingOrderId == null
                            ? "Order placed successfully!"
                            : "Order updated successfully!";

                    Toast.makeText(
                            OrderActivity.this,
                            message,
                            Toast.LENGTH_SHORT
                    ).show();

                    Intent intent = new Intent(
                            OrderActivity.this,
                            ListActivity.class
                    );

                    intent.addFlags(
                            Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                    Intent.FLAG_ACTIVITY_SINGLE_TOP
                    );

                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e -> {

                    Log.e("QUICKBITE", "Failed to save order", e);

                    btnPlaceOrder.setEnabled(true);
                    btnPlaceOrder.setText(
                            editingOrderId == null ? "Place Order" : "Update Order"
                    );

                    Toast.makeText(
                            OrderActivity.this,
                            "Failed: " + e.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                });
    }
}
