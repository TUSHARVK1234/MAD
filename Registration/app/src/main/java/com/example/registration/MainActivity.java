package com.example.registration;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etConfirmPassword, etPhone;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link XML to Java
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etPhone = findViewById(R.id.etPhone);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String pass = etPassword.getText().toString();
            String cpass = etConfirmPassword.getText().toString();
            String phone = etPhone.getText().toString();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()
                    || cpass.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this,
                        "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (!pass.equals(cpass)) {
                Toast.makeText(this,
                        "Passwords do not match", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Registration Successful", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
