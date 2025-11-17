package com.example.prak5luasdanvolume;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class JajarGenjangActivity extends AppCompatActivity {

    private EditText etAlas, etTinggi;
    private TextView tvHasil, tvHeader;
    private Button btnHitung, btnBack, btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jajargenjang);

        etAlas = findViewById(R.id.et_alas);
        etTinggi = findViewById(R.id.et_tinggi);
        tvHasil = findViewById(R.id.tv_hasil);
        tvHeader = findViewById(R.id.tvHeader);
        btnHitung = findViewById(R.id.btn_hitung);
        btnBack = findViewById(R.id.btnBack);
        btnClose = findViewById(R.id.btnClose);

        tvHeader.setText("Luas Jajargenjang");

        btnHitung.setOnClickListener(v -> {
            String strAlas = etAlas.getText().toString().trim();
            String strTinggi = etTinggi.getText().toString().trim();

            if (TextUtils.isEmpty(strAlas) || TextUtils.isEmpty(strTinggi)) {
                Toast.makeText(this, "Harap isi semua field", Toast.LENGTH_SHORT).show();
                return;
            }

            double alas = Double.parseDouble(strAlas);
            double tinggi = Double.parseDouble(strTinggi);
            double luas = alas * tinggi;
            tvHasil.setText("Luas = " + luas);
        });

        btnBack.setOnClickListener(v -> finish());
        btnClose.setOnClickListener(v -> finishAffinity());
    }
}
