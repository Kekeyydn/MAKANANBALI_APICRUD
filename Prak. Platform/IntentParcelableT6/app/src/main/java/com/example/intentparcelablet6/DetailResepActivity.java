package com.example.intentparcelablet6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailResepActivity extends AppCompatActivity {

    private TextView tvJudul, tvBahan, tvLangkah;
    private ImageView ivFoto;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_resep);

        tvJudul = findViewById(R.id.tv_judul);
        tvBahan = findViewById(R.id.tv_bahan);
        tvLangkah = findViewById(R.id.tv_langkah);
        ivFoto = findViewById(R.id.iv_foto);
        btnBack = findViewById(R.id.btn_back);

        // Ambil data Parcelable dari Intent
        Resep resep = getIntent().getParcelableExtra(MainActivity.EXTRA_RESEP);

        if (resep != null) {
            tvJudul.setText(resep.getJudul());
            tvBahan.setText(resep.getBahan());
            tvLangkah.setText(resep.getLangkah());
            ivFoto.setImageResource(resep.getFotoResep());
        }

        // Tombol back
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DetailResepActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
