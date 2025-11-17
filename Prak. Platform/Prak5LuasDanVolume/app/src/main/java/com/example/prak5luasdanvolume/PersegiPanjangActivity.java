package com.example.prak5luasdanvolume;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PersegiPanjangActivity extends AppCompatActivity {

    private EditText etPanjang, etLebar;
    private TextView tvHasil, tvHeader;
    private Button btnHitung, btnBack, btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_persegipanjang);

        etPanjang = findViewById(R.id.et_panjang);
        etLebar = findViewById(R.id.et_lebar);
        tvHasil = findViewById(R.id.tv_hasil);
        tvHeader = findViewById(R.id.tvHeader);
        btnHitung = findViewById(R.id.btn_hitung);
        btnBack = findViewById(R.id.btnBack);
        btnClose = findViewById(R.id.btnClose);

        tvHeader.setText("Luas Persegi Panjang");

        btnHitung.setOnClickListener(v -> {
            String strPanjang = etPanjang.getText().toString().trim();
            String strLebar = etLebar.getText().toString().trim();

            if (TextUtils.isEmpty(strPanjang) || TextUtils.isEmpty(strLebar)) {
                Toast.makeText(this, "Harap isi semua field", Toast.LENGTH_SHORT).show();
                return;
            }

            double panjang = Double.parseDouble(strPanjang);
            double lebar = Double.parseDouble(strLebar);
            double luas = panjang * lebar;
            tvHasil.setText("Luas = " + luas);
        });

        btnBack.setOnClickListener(v -> finish());
        btnClose.setOnClickListener(v -> finishAffinity());
    }
}
