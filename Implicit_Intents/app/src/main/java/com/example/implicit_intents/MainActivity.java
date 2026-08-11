package com.example.implicit_intents;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Intent intent, chooser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClick(View view) {

        if (view.getId() == R.id.map) {

            intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("geo:10.065206,76.629128"));

            chooser = Intent.createChooser(intent, "Open Maps");
            startActivity(chooser);
        }

        else if (view.getId() == R.id.play) {

            intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=gov.nasa"));

            chooser = Intent.createChooser(intent, "Open Play Store");
            startActivity(chooser);
        }

        else if (view.getId() == R.id.email) {

            intent = new Intent(Intent.ACTION_SEND);

            String[] to = {"sa.mca.mace@gmail.com"};

            intent.putExtra(Intent.EXTRA_EMAIL, to);
            intent.putExtra(Intent.EXTRA_SUBJECT, "From Android App");
            intent.putExtra(Intent.EXTRA_TEXT, "This is my first email.");

            intent.setType("message/rfc822");

            chooser = Intent.createChooser(intent, "Send Email");
            startActivity(chooser);
        }

        else if (view.getId() == R.id.msg) {

            intent = new Intent(Intent.ACTION_SEND);

            Uri image = Uri.parse("android.resource://" +
                    getPackageName() + "/" + R.drawable.baby);

            intent.putExtra(Intent.EXTRA_STREAM, image);
            intent.putExtra(Intent.EXTRA_TEXT, "Image from Android App");

            intent.setType("image/*");

            chooser = Intent.createChooser(intent, "Share Image");
            startActivity(chooser);
        }
    }
}