package com.example.sharedpreferences;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText username, email;
    Button submit;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        email = findViewById(R.id.email);
        submit = findViewById(R.id.submit);

        sp = getSharedPreferences("MyData", MODE_PRIVATE);

        if(sp.contains("username"))
            username.setText(sp.getString("username",""));

        if(sp.contains("email"))
            email.setText(sp.getString("email",""));

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences.Editor editor = sp.edit();

                editor.putString("username",
                        username.getText().toString());

                editor.putString("email",
                        email.getText().toString());

                editor.apply();

                Intent i = new Intent(MainActivity.this,
                        MainActivity2.class);

                startActivity(i);
            }
        });

    }
}