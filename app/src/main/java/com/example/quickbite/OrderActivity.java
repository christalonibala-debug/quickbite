package com.example.quickbite;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class OrderActivity extends AppCompatActivity {

    private TextView tvWelcome, tvQuantityLabel;
    private Spinner spFoodMenu;
    private RadioGroup rgDiningOption;
    private CheckBox cbSpicy, cbCutlery;
    private SeekBar sbQuantity;
    private EditText etCustomNote;
    private Button btnSubmitOrder, btnViewOrders;

    private DatabaseReference databaseOrders;
    private String customerName = "Student";
    private int selectedQuantity = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        databaseOrders = FirebaseDatabase.getInstance("https://quickbite-abdf3-default-rtdb.asia-southeast1.firebasedatabase.app").getReference("orders");

        if (getIntent().hasExtra("CUSTOMER_NAME")) {
            customerName = getIntent().getStringExtra("CUSTOMER_NAME");
        }

        tvWelcome = findViewById(R.id.tvWelcome);
        tvQuantityLabel = findViewById(R.id.tvQuantityLabel);
        spFoodMenu = findViewById(R.id.spFoodMenu);
        rgDiningOption = findViewById(R.id.rgDiningOption);
        cbSpicy = findViewById(R.id.cbSpicy);
        cbCutlery = findViewById(R.id.cbCutlery);
        sbQuantity = findViewById(R.id.sbQuantity);
        etCustomNote = findViewById(R.id.etCustomNote);
        btnSubmitOrder = findViewById(R.id.btnSubmitOrder);
        btnViewOrders = findViewById(R.id.btnViewOrders);

        tvWelcome.setText("Hello, " + customerName + "!");

        String[] menus = {"Special Fried Rice", "Crispy Spicy Chicken", "Chicken Noodle Soup", "Soto Chicken Rice", "Iced Sweet Tea"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, menus);
        spFoodMenu.setAdapter(adapter);

        sbQuantity.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                selectedQuantity = (progress < 1) ? 1 : progress;
                tvQuantityLabel.setText("Quantity: " + selectedQuantity);
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        btnSubmitOrder.setOnClickListener(v -> saveOrderToFirebase());

        btnViewOrders.setOnClickListener(v -> {
            Intent intent = new Intent(OrderActivity.this, ListActivity.class);
            startActivity(intent);
        });
    }

    private void saveOrderToFirebase() {
        Toast.makeText(this, "Sending to Firebase...", Toast.LENGTH_SHORT).show();

        String foodMenu = spFoodMenu.getSelectedItem().toString();
        int selectedRadioId = rgDiningOption.getCheckedRadioButtonId();
        RadioButton rbSelected = findViewById(selectedRadioId);
        String diningOption = rbSelected.getText().toString();

        StringBuilder notesBuilder = new StringBuilder();
        if (cbSpicy.isChecked()) notesBuilder.append("Extra Spicy, ");
        if (cbCutlery.isChecked()) notesBuilder.append("Include Cutlery, ");
        String customNote = etCustomNote.getText().toString().trim();
        if (!customNote.isEmpty()) notesBuilder.append(customNote);

        String finalNotes = notesBuilder.length() > 0 ? notesBuilder.toString() : "Standard";

        String id = databaseOrders.push().getKey();
        OrderModel order = new OrderModel(id, customerName, foodMenu, diningOption, finalNotes, selectedQuantity);

        if (id != null) {
            databaseOrders.child(id).setValue(order)
                    .addOnSuccessListener(aVoid -> Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show())
                    .addOnFailureListener(e -> Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_LONG).show());
        } else {
            Toast.makeText(this, "Error: Generated ID is null", Toast.LENGTH_LONG).show();
        }
    }
}