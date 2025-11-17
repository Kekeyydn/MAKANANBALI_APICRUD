package com.example.perpustakaan.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.perpustakaan.R;
import com.example.perpustakaan.db.DbHelper;
import com.example.perpustakaan.model.Borrow;

public class UpdateActivity extends AppCompatActivity {

    private DbHelper dbHelper;
    private EditText etNama, etJudul, etTanggal;
    private Spinner spinnerStatus;
    private Button btnUpdate;
    private Borrow borrow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);
        dbHelper = new DbHelper(this);

        etNama = findViewById(R.id.edt_nama);
        etJudul = findViewById(R.id.edt_judul);
        etTanggal = findViewById(R.id.edt_tanggal);
        spinnerStatus = findViewById(R.id.spinner_status);
        btnUpdate = findViewById(R.id.btn_update);

        String[] statuses = {"Dipinjam", "Dikembalikan"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statuses);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        Intent intent = getIntent();
        borrow = (Borrow) intent.getSerializableExtra("borrow");

        if (borrow != null) {
            etNama.setText(borrow.getNamaPeminjam());
            etJudul.setText(borrow.getJudulBuku());
            etTanggal.setText(borrow.getTanggalPinjam());
            int pos = borrow.getStatus().equals("Dikembalikan") ? 1 : 0;
            spinnerStatus.setSelection(pos);
        }

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nama = etNama.getText().toString().trim();
                String judul = etJudul.getText().toString().trim();
                String tanggal = etTanggal.getText().toString().trim();
                String status = spinnerStatus.getSelectedItem().toString();

                if (nama.isEmpty() || judul.isEmpty() || tanggal.isEmpty()) {
                    Toast.makeText(UpdateActivity.this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
                    return;
                }

                dbHelper.updateBorrow(borrow.getId(), nama, judul, tanggal, status);
                Toast.makeText(UpdateActivity.this, "Data diupdate", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
