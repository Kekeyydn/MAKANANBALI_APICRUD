package com.example.utsplatform_002;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;

public class ImpianActivity extends AppCompatActivity {

    TextView tvDeskripsi, tvNamaProfesi, tvLokasi, tvKeunikan;
    ImageView imgProfesi;
    Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_impian);

        tvDeskripsi = findViewById(R.id.tv_deskripsi_profesi);
        tvNamaProfesi = findViewById(R.id.tv_nama_profesi);
        tvLokasi = findViewById(R.id.tv_lokasi);
        tvKeunikan = findViewById(R.id.tv_keunikan);
        imgProfesi = findViewById(R.id.img_profesi);
        btnKembali = findViewById(R.id.btn_kembali);

        // Ambil data dari intent
        Intent intent = getIntent();
        String deskripsi = intent.getStringExtra("deskripsi");
        String namaProfesi = intent.getStringExtra("profesi");
        String lokasi = intent.getStringExtra("lokasi");
        String keunikan = intent.getStringExtra("keunikan");
        int gambar = intent.getIntExtra("gambar_profesi", R.drawable.qa_engineer);

        // Tampilkan data ke UI
        tvDeskripsi.setText(deskripsi);
        tvNamaProfesi.setText("Nama Profesi: " + namaProfesi);
        tvLokasi.setText("Lokasi: " + lokasi);
        tvKeunikan.setText("Keunikan: " + keunikan);
        imgProfesi.setImageResource(gambar);

        // Tombol kembali
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // kembali ke halaman hobby
            }
        });
    }
}
