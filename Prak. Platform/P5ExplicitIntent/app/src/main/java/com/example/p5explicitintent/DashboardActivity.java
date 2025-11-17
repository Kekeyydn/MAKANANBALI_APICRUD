package com.example.p5explicitintent;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class DashboardActivity extends AppCompatActivity {
    Button btnProduk1, btnProduk2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnProduk1 = findViewById(R.id.btnProduk1);
        btnProduk2 = findViewById(R.id.btnProduk2);

        btnProduk1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, DetailActivity.class);
                intent.putExtra("nama", "Laptop ASUS Vivobook 16X");
                intent.putExtra("harga", "Rp 10.000.000");
                intent.putExtra("deskripsi", "Laptop gaming dengan prosesor Intel i5, RAM 8GB, dan GPU Laptop NVIDIA® GeForce RTX™.");
                intent.putExtra("gambar", R.drawable.laptop);
                startActivity(intent);
            }
        });

        btnProduk2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this, DetailActivity.class);
                intent.putExtra("nama", "Smartphone Samsung S24");
                intent.putExtra("harga", "Rp 12.000.000");
                intent.putExtra("deskripsi", "Smartphone flagship dengan layar AMOLED 6.8 inci dan kamera 200MP.");
                intent.putExtra("gambar", R.drawable.samsung);
                startActivity(intent);
            }
        });
    }
}