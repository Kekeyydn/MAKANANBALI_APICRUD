package com.example.splashscreendompetku;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etTanggal, etPemasukan, etPengeluaran;
    private TextView tvSisaUang;
    private Button btnSubmit, btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inisialisasi komponen dari XML
        etTanggal = findViewById(R.id.et_tanggal);
        etPemasukan = findViewById(R.id.et_pemasukan);
        etPengeluaran = findViewById(R.id.et_pengeluaran);
        tvSisaUang = findViewById(R.id.tv_sisa_uang);
        btnSubmit = findViewById(R.id.btn_submit);
        btnClose = findViewById(R.id.btn_close);

        // Event klik tombol submit
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitungSisaUang();
            }
        });

        // Event klik tombol close
        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity(); // Menutup semua activity dan keluar aplikasi
            }
        });
    }

    private void hitungSisaUang() {
        String tanggalStr = etTanggal.getText().toString().trim();
        String pemasukanStr = etPemasukan.getText().toString().trim();
        String pengeluaranStr = etPengeluaran.getText().toString().trim();

        if (tanggalStr.isEmpty()) {
            Toast.makeText(this, "Tanggal harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        if (pemasukanStr.isEmpty() || pengeluaranStr.isEmpty()) {
            Toast.makeText(this, "Harap isi pemasukan dan pengeluaran", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double pemasukan = Double.parseDouble(pemasukanStr);
            double pengeluaran = Double.parseDouble(pengeluaranStr);

            double sisa = pemasukan - pengeluaran;

            // Format ke Rupiah
            NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
            String hasilFormat = formatRupiah.format(sisa);

            tvSisaUang.setText(hasilFormat);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Input tidak valid", Toast.LENGTH_SHORT).show();
        }
    }
}
