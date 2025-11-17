package com.example.intentpojot6;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailMusikActivity extends AppCompatActivity {

    private TextView tvJudul, tvPenyanyi, tvDurasi, tvGenre;
    private Button btnPlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_musik);

        tvJudul = findViewById(R.id.tv_judul);
        tvPenyanyi = findViewById(R.id.tv_penyanyi);
        tvDurasi = findViewById(R.id.tv_durasi);
        tvGenre = findViewById(R.id.tv_genre);
        btnPlay = findViewById(R.id.btn_play);

        Musik musik = (Musik) getIntent().getSerializableExtra(MainActivity.EXTRA_MUSIK);

        if (musik != null) {
            tvJudul.setText("Judul: " + musik.getJudul());
            tvPenyanyi.setText("Penyanyi: " + musik.getPenyanyi());
            tvDurasi.setText("Durasi: " + musik.getDurasi());
            tvGenre.setText("Genre: " + musik.getGenre());

            btnPlay.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(musik.getYoutubeUrl()));
                startActivity(intent);
            });
        }
    }
}
