package com.example.p5implicitintent;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    Button btnShop1, btnShop2, btnShop3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnShop1 = findViewById(R.id.btnShop1);
        btnShop2 = findViewById(R.id.btnShop2);
        btnShop3 = findViewById(R.id.btnShop3);

        //Implicit Intent ke Maps

        // Beskabean Cinere
        btnShop1.setOnClickListener(v -> {
            Uri location = Uri.parse("https://maps.google.com/?q=Beskabean+Cinere");
            Intent intent = new Intent(Intent.ACTION_VIEW, location);
            intent.setPackage("com.google.android.apps.maps");
            startActivity(intent);
        });

        // Tens Coffee Cinere
        btnShop2.setOnClickListener(v -> {
            Uri location = Uri.parse("https://maps.google.com/?q=Tens+Coffee+Cinere");
            Intent intent = new Intent(Intent.ACTION_VIEW, location);
            intent.setPackage("com.google.android.apps.maps");
            startActivity(intent);
        });

        // Forestree Cinere
        btnShop3.setOnClickListener(v -> {
            Uri location = Uri.parse("https://maps.google.com/?q=Forestree+Cinere");
            Intent intent = new Intent(Intent.ACTION_VIEW, location);
            intent.setPackage("com.google.android.apps.maps");
            startActivity(intent);
        });
    }
}
