package com.example.t3keluarga;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set judul header (ActionBar)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Profile Saya");
        }

        // Ambil Button berdasarkan id
        Button btnClick = findViewById(R.id.btnClick);

        // Event saat tombol ditekan
        btnClick.setOnClickListener(v ->
                Toast.makeText(this, "Tombol ditekan!", Toast.LENGTH_SHORT).show()
        );
    }
}
