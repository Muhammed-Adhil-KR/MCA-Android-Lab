package com.example.registartionform;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView summary;
    Button back, confirm;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        summary = findViewById(R.id.summary);
        back = findViewById(R.id.back);
        confirm = findViewById(R.id.confirm);

        sp = getSharedPreferences("Registration", MODE_PRIVATE);

        showData();

        back.setOnClickListener(v -> {
            finish();
        });

        confirm.setOnClickListener(v -> {

            LayoutInflater inflater = getLayoutInflater();

            View view = inflater.inflate(
                    R.layout.custom_toast,
                    null
            );

            Toast toast = new Toast(MainActivity2.this);

            toast.setDuration(Toast.LENGTH_LONG);
            toast.setView(view);
            toast.show();
        });
    }

    private void showData() {

        String name = sp.getString("name", "Not available");
        String email = sp.getString("email", "Not available");
        String category = sp.getString("category", "Not available");

        String workshops = "";

        if (sp.getBoolean("android", false)) {
            workshops += "• Android Development\n";
        }

        if (sp.getBoolean("aiml", false)) {
            workshops += "• AI & ML\n";
        }

        if (sp.getBoolean("cyber", false)) {
            workshops += "• Cybersecurity\n";
        }

        if (workshops.isEmpty()) {
            workshops = "No workshops selected";
        }

        String data =
                "Name : " + name +
                        "\n\nEmail : " + email +
                        "\n\nCategory : " + category +
                        "\n\nWorkshops:\n" + workshops;

        summary.setText(data);
    }
}