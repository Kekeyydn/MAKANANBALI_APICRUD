package com.example.plantp10;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailTanamanActivity extends AppCompatActivity {

    ImageView ivGambarDetail;
    TextView tvNamaDetail, tvJenisDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_tanaman);

        ivGambarDetail = findViewById(R.id.ivGambarDetail);
        tvNamaDetail = findViewById(R.id.tvNamaDetail);
        tvJenisDetail = findViewById(R.id.tvJenisDetail);

        // Ambil data dari Intent
        String nama = getIntent().getStringExtra("nama");
        String jenis = getIntent().getStringExtra("jenis");
        int gambar = getIntent().getIntExtra("gambar", 0);

        // Tampilkan data ke layout
        ivGambarDetail.setImageResource(gambar);
        tvNamaDetail.setText(nama);
        tvJenisDetail.setText(jenis);
    }
}
