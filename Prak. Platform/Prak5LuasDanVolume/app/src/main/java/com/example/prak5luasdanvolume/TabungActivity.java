package com.example.prak5luasdanvolume;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TabungActivity extends AppCompatActivity {

    private EditText etJari, etTinggi;
    private TextView tvHasil, tvHeader;
    private Button btnHitung, btnBack, btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabung);

        etJari = findViewById(R.id.et_jari);
        etTinggi = findViewById(R.id.et_tinggi);
        tvHasil = findViewById(R.id.tv_hasil);
        tvHeader = findViewById(R.id.tvHeader);
        btnHitung = findViewById(R.id.btn_hitung);
        btnBack = findViewById(R.id.btnBack);
        btnClose = findViewById(R.id.btnClose);

        tvHeader.setText("Volume Tabung");

        btnHitung.setOnClickListener(v -> {
            String strJari = etJari.getText().toString().trim();
            String strTinggi = etTinggi.getText().toString().trim();

            if (TextUtils.isEmpty(strJari) || TextUtils.isEmpty(strTinggi)) {
                Toast.makeText(this, "Harap isi semua field", Toast.LENGTH_SHORT).show();
                return;
            }

            double jari = Double.parseDouble(strJari);
            double tinggi = Double.parseDouble(strTinggi);
            double volume = Math.PI * jari * jari * tinggi;
            tvHasil.setText("Volume = " + volume);
        });


        btnBack.setOnClickListener(v -> finish());
        btnClose.setOnClickListener(v -> finishAffinity());
    }
}
