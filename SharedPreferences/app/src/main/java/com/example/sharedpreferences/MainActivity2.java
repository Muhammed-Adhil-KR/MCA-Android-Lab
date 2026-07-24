package com.example.sharedpreferences;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    TextView txtUser, txtEmail;
    Button previous;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        txtUser = findViewById(R.id.txtUser);
        txtEmail = findViewById(R.id.txtEmail);
        previous = findViewById(R.id.previous);

        sp = getSharedPreferences("MyData", MODE_PRIVATE);

        txtUser.setText("Username : "
                + sp.getString("username",""));

        txtEmail.setText("Email : "
                + sp.getString("email",""));

        previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(MainActivity2.this,
                        MainActivity.class);

                startActivity(i);

            }
        });

    }
}