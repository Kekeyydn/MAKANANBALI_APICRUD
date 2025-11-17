package com.example.kelompokproject.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.kelompokproject.R;
import com.example.kelompokproject.db.DbHelper;
import com.example.kelompokproject.model.Anggota;

public class UpdateActivity extends AppCompatActivity {

    private DbHelper dbHelper;
    private EditText etNama, etNim, etEmail, etKelompok, etAplikasi;
    private Button btnUpdate;
    private Anggota anggota;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        dbHelper = new DbHelper(this);

        etNama = findViewById(R.id.edt_nama);
        etNim = findViewById(R.id.edt_nim);
        etEmail = findViewById(R.id.edt_email);
        etKelompok = findViewById(R.id.edt_kelompok);
        etAplikasi = findViewById(R.id.edt_aplikasi);
        btnUpdate = findViewById(R.id.btn_update);

        Intent intent = getIntent();
        anggota = (Anggota) intent.getSerializableExtra("anggota");

        // tampilkan data lama ke field
        etNama.setText(anggota.getNama());
        etNim.setText(anggota.getNim());
        etEmail.setText(anggota.getEmail());
        etKelompok.setText(anggota.getKelompok());
        etAplikasi.setText(anggota.getAplikasi());

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dbHelper.updateAnggota(
                        anggota.getId(),
                        etNama.getText().toString(),
                        etNim.getText().toString(),
                        etEmail.getText().toString(),
                        etKelompok.getText().toString(),
                        etAplikasi.getText().toString()
                );

                Toast.makeText(UpdateActivity.this, "Data berhasil diupdate!", Toast.LENGTH_SHORT).show();
                finish(); // kembali ke list
            }
        });
    }
}
