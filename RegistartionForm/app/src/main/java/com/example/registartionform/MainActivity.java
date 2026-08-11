package com.example.registartionform;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText name, email;
    RadioGroup category;
    CheckBox android, aiml, cyber;
    Button submit;

    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);

        category = findViewById(R.id.category);

        android = findViewById(R.id.android);
        aiml = findViewById(R.id.aiml);
        cyber = findViewById(R.id.cyber);

        submit = findViewById(R.id.submit);

        sp = getSharedPreferences("Registration", MODE_PRIVATE);

        submit.setOnClickListener(v -> {

            String n = name.getText().toString().trim();
            String e = email.getText().toString().trim();

            if (n.isEmpty()) {
                name.setError("Enter name");
                name.requestFocus();
                return;
            }

            if (e.isEmpty()) {
                email.setError("Enter email");
                email.requestFocus();
                return;
            }

            int selectedId = category.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(
                        MainActivity.this,
                        "Select Student or Professional",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (!android.isChecked() &&
                    !aiml.isChecked() &&
                    !cyber.isChecked()) {

                Toast.makeText(
                        MainActivity.this,
                        "Select at least one workshop",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            RadioButton selected =
                    findViewById(selectedId);

            String cat = selected.getText().toString();

            SharedPreferences.Editor editor = sp.edit();

            editor.putString("name", n);
            editor.putString("email", e);
            editor.putString("category", cat);

            editor.putBoolean("android", android.isChecked());
            editor.putBoolean("aiml", aiml.isChecked());
            editor.putBoolean("cyber", cyber.isChecked());

            editor.apply();

            Intent intent = new Intent(
                    MainActivity.this,
                    MainActivity2.class
            );

            startActivity(intent);
        });
    }
}