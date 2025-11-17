package com.example.quizp7_002;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class JadwalActivity extends AppCompatActivity {

    TextView seninView, selasaView, rabuView, kamisView, jumatView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jadwal);

        // Hubungkan komponen dari XML
        seninView = findViewById(R.id.text_senin);
        selasaView = findViewById(R.id.text_selasa);
        rabuView = findViewById(R.id.text_rabu);
        kamisView = findViewById(R.id.text_kamis);
        jumatView = findViewById(R.id.text_jumat);

        // Ambil data dari Intent
        String senin = getIntent().getStringExtra("senin");
        String selasa = getIntent().getStringExtra("selasa");
        String rabu = getIntent().getStringExtra("rabu");
        String kamis = getIntent().getStringExtra("kamis");
        String jumat = getIntent().getStringExtra("jumat");

        // Tampilkan hasil ke masing-masing TextView
        seninView.setText(senin);
        selasaView.setText(selasa);
        rabuView.setText(rabu);
        kamisView.setText(kamis);
        jumatView.setText(jumat);
    }
}
