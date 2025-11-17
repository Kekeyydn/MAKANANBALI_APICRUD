package com.example.p6tugasniputu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BiodataActivity extends AppCompatActivity {

    private ImageView ivFoto;
    private TextView tvNama, tvNim, tvAlamat, tvHobi, tvCitaCita;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_biodata);

        ivFoto = findViewById(R.id.iv_foto);
        tvNama = findViewById(R.id.tv_nama);
        tvNim = findViewById(R.id.tv_nim);
        tvAlamat = findViewById(R.id.tv_alamat);
        tvHobi = findViewById(R.id.tv_hobi);
        tvCitaCita = findViewById(R.id.tv_citacita);
        btnBack = findViewById(R.id.btn_back);

        // Ambil data person dari intent
        Person person = getIntent().getParcelableExtra(MainActivity.EXTRA_PERSON);

        if (person != null) {
            ivFoto.setImageResource(R.drawable.foto_kayla);
            tvNama.setText( person.getName());
            tvNim.setText( person.getNim());
            tvAlamat.setText( person.getAddress());
            tvHobi.setText( person.getHobby());
            tvCitaCita.setText( person.getCitacita());
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backIntent = new Intent(BiodataActivity.this, MainActivity.class);
                startActivity(backIntent);
                finish();
            }
        });
    }
}
