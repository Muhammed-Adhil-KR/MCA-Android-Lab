package com.example.custom_toast;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.custom_toast.R;

public class MainActivity extends AppCompatActivity {

    EditText user, pwd;
    Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        user = findViewById(R.id.user);
        pwd = findViewById(R.id.pwd);
        login = findViewById(R.id.login);

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String u = user.getText().toString();
                String p = pwd.getText().toString();

                if (u.equals("adhil") && p.equals("123")) {

                    LayoutInflater inflater = getLayoutInflater();

                    View view = inflater.inflate(
                            R.layout.toast_layout,
                            (ViewGroup) findViewById(R.id.toast_id)
                    );

                    Toast toast = new Toast(MainActivity.this);

                    toast.setDuration(Toast.LENGTH_LONG);
                    toast.setGravity(Gravity.TOP, 0, 200);
                    toast.setView(view);
                    toast.show();

                } else {

                    Toast.makeText(
                            MainActivity.this,
                            "Invalid Login",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }
        });
    }
}