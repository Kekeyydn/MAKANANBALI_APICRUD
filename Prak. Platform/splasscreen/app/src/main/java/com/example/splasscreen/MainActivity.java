package com.example.splasscreen;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Durasi splash screen dalam milidetik (10000 = 10 detik)
    private static final int WAKTU_LOADING = 10000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // huruf kecil "layout"

        new Handler().postDelayed(() -> {
            // Setelah waktu loading selesai, pindah ke HomeActivity
            Intent homeIntent = new Intent(MainActivity.this, Home.class);
            startActivity(homeIntent);
            finish();
        }, WAKTU_LOADING);
    }
}
