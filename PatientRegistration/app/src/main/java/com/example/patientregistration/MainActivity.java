package com.example.patientregistration;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText name, age, phone, email, blood, address;
    RadioGroup gender;
    Button register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        age = findViewById(R.id.age);
        phone = findViewById(R.id.phone);
        email = findViewById(R.id.email);
        blood = findViewById(R.id.blood);
        address = findViewById(R.id.address);

        gender = findViewById(R.id.gender);
        register = findViewById(R.id.register);

        register.setOnClickListener(v -> {

            String n = name.getText().toString().trim();
            String a = age.getText().toString().trim();
            String p = phone.getText().toString().trim();
            String e = email.getText().toString().trim();
            String b = blood.getText().toString().trim();
            String ad = address.getText().toString().trim();

            // Check empty fields
            if (n.isEmpty() || a.isEmpty() || p.isEmpty()
                    || e.isEmpty() || b.isEmpty() || ad.isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Get selected gender
            int id = gender.getCheckedRadioButtonId();

            if (id == -1) {

                Toast.makeText(
                        MainActivity.this,
                        "Please select gender",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            RadioButton selectedGender = findViewById(id);
            String g = selectedGender.getText().toString();

            // Create Intent
            Intent intent = new Intent(
                    MainActivity.this,
                    MainActivity2.class
            );

            // Send patient details
            intent.putExtra("name", n);
            intent.putExtra("age", a);
            intent.putExtra("gender", g);
            intent.putExtra("phone", p);
            intent.putExtra("email", e);
            intent.putExtra("blood", b);
            intent.putExtra("address", ad);

            // Open Activity 2
            startActivity(intent);
        });
    }
}