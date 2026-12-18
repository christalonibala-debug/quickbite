package com.example.quickbite;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername, etStudentId, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etStudentId = findViewById(R.id.etStudentId);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String name = etUsername.getText().toString().trim();
            String studentId = etStudentId.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || studentId.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Full Name, Student ID, and Password are required!", Toast.LENGTH_SHORT).show();
            } else {
                // Move to OrderActivity using Intent
                Intent intent = new Intent(MainActivity.this, OrderActivity.class);
                intent.putExtra("CUSTOMER_NAME", name + " (" + studentId + ")");
                startActivity(intent);
            }
        });
    }
}