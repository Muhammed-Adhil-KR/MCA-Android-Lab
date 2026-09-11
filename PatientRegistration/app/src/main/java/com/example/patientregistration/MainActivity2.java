package com.example.patientregistration;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView details;
    Button back, confirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main2);

        details = findViewById(R.id.details);
        back = findViewById(R.id.back);
        confirm = findViewById(R.id.confirm);

        // Receive Intent from MainActivity
        Intent intent = getIntent();

        String name = intent.getStringExtra("name");
        String age = intent.getStringExtra("age");
        String gender = intent.getStringExtra("gender");
        String phone = intent.getStringExtra("phone");
        String email = intent.getStringExtra("email");
        String blood = intent.getStringExtra("blood");
        String address = intent.getStringExtra("address");

        // Create summary text
        String data =
                "Name : " + name +
                        "\n\nAge : " + age +
                        "\n\nGender : " + gender +
                        "\n\nPhone : " + phone +
                        "\n\nEmail : " + email +
                        "\n\nBlood Group : " + blood +
                        "\n\nAddress : " + address;

        details.setText(data);

        // Go back to first Activity
        back.setOnClickListener(v -> {
            finish();
        });

        // Confirm registration
        confirm.setOnClickListener(v -> {

            Toast.makeText(
                    MainActivity2.this,
                    "Patient Registration Confirmed",
                    Toast.LENGTH_LONG
            ).show();

        });
    }
}