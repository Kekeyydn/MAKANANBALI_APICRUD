package com.example.a002_uts;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class DestinasiImpianActivity extends AppCompatActivity {

    TextView tvJudulDestinasi, tvNamaDestinasi, tvDeskripsiDestinasi;
    ImageView imgDestinasi;
    Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destinasi_impian);

        // Inisialisasi komponen
        tvJudulDestinasi = findViewById(R.id.tv_judul_destinasi);
        tvNamaDestinasi = findViewById(R.id.tv_nama_destinasi);
        tvDeskripsiDestinasi = findViewById(R.id.tv_deskripsi_destinasi);
        imgDestinasi = findViewById(R.id.img_destinasi);
        btnKembali = findViewById(R.id.btn_kembali);

        // Supaya teks bisa digulir kalau panjang
        tvDeskripsiDestinasi.setMovementMethod(new ScrollingMovementMethod());

        // Ambil data dari Intent
        Intent intent = getIntent();
        String namaDestinasi = intent.getStringExtra("nama_destinasi");
        String lokasiDestinasi = intent.getStringExtra("lokasi_destinasi");
        String keunikanDestinasi = intent.getStringExtra("keunikan_destinasi");


        // Set tampilan teks
        tvJudulDestinasi.setText(getString(R.string.judul_destinasi));
        tvNamaDestinasi.setText(namaDestinasi);

        String deskripsiLengkap = "📍 Lokasi: " + lokasiDestinasi + "\n\n"
                + "✨ Keunikan:\n" + keunikanDestinasi;
        tvDeskripsiDestinasi.setText(deskripsiLengkap);

        // Gambar destinasi
        imgDestinasi.setImageResource(R.drawable.lombok);

        // Tombol kembali
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backIntent = new Intent(DestinasiImpianActivity.this, MakananFavoriteActivity.class);
                startActivity(backIntent);
                finish();
            }
        });
    }
}
