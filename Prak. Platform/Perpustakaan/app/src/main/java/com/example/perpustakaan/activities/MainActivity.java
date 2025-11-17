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

public class MainActivity extends AppCompatActivity {

    private DbHelper dbHelper;
    private EditText etNama, etJudul, etTanggal;
    private Spinner spinnerStatus;
    private Button btnSave, btnList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DbHelper(this);

        etNama = findViewById(R.id.edt_nama);
        etJudul = findViewById(R.id.edt_judul);
        etTanggal = findViewById(R.id.edt_tanggal);
        spinnerStatus = findViewById(R.id.spinner_status);
        btnSave = findViewById(R.id.btn_save);
        btnList = findViewById(R.id.btn_list);

        String[] statuses = {"Dipinjam", "Dikembalikan"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statuses);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nama = etNama.getText().toString().trim();
                String judul = etJudul.getText().toString().trim();
                String tanggal = etTanggal.getText().toString().trim();
                String status = spinnerStatus.getSelectedItem().toString();

                if (nama.isEmpty() || judul.isEmpty() || tanggal.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
                    return;
                }

                long id = dbHelper.addBorrow(nama, judul, tanggal, status);
                if (id != -1) {
                    Toast.makeText(MainActivity.this, "Data tersimpan", Toast.LENGTH_SHORT).show();
                    etNama.setText("");
                    etJudul.setText("");
                    etTanggal.setText("");
                    spinnerStatus.setSelection(0);
                } else {
                    Toast.makeText(MainActivity.this, "Gagal menyimpan", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnList.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ListBorrowActivity.class);
            startActivity(i);
        });
    }
}
