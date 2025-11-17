package com.example.p5explicitintent;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {
    TextView tvNama, tvHarga, tvDeskripsi, tvHeader;
    ImageView ivGambar;
    Button btnBack, btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvNama = findViewById(R.id.tvNama);
        tvHarga = findViewById(R.id.tvHarga);
        tvDeskripsi = findViewById(R.id.tvDeskripsi);
        ivGambar = findViewById(R.id.ivGambar);
        tvHeader = findViewById(R.id.tvHeader);

        btnBack = findViewById(R.id.btnBack);
        btnClose = findViewById(R.id.btnClose);

        // Ambil data dari Intent
        Intent intent = getIntent();
        String nama = intent.getStringExtra("nama");
        String harga = intent.getStringExtra("harga");
        String deskripsi = intent.getStringExtra("deskripsi");
        int gambar = intent.getIntExtra("gambar", 0);

        // Set data ke UI
        tvNama.setText(nama);
        tvHarga.setText(harga);
        tvDeskripsi.setText(deskripsi);
        tvHeader.setText(nama);
        if (gambar != 0) {
            ivGambar.setImageResource(gambar);
        }

        // Tombol kembali ke Dashboard
        btnBack.setOnClickListener(v -> finish());

        // Tombol tutup aplikasi
        btnClose.setOnClickListener(v -> finishAffinity());
    }
}
