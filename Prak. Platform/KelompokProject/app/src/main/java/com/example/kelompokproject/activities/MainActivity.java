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

public class MainActivity extends AppCompatActivity {

    private DbHelper dbHelper;
    private EditText etNama, etNim, etEmail, etKelompok, etAplikasi;
    private Button btnSave, btnList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DbHelper(this);

        etNama = findViewById(R.id.edt_nama);
        etNim = findViewById(R.id.edt_nim);
        etEmail = findViewById(R.id.edt_email);
        etKelompok = findViewById(R.id.edt_kelompok);
        etAplikasi = findViewById(R.id.edt_aplikasi);
        btnSave = findViewById(R.id.btn_save);
        btnList = findViewById(R.id.btn_list);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                long result = dbHelper.addAnggota(
                        etNama.getText().toString(),
                        etNim.getText().toString(),
                        etEmail.getText().toString(),
                        etKelompok.getText().toString(),
                        etAplikasi.getText().toString()
                );

                if (result != -1) {
                    Toast.makeText(MainActivity.this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show();
                    etNama.setText("");
                    etNim.setText("");
                    etEmail.setText("");
                    etKelompok.setText("");
                    etAplikasi.setText("");
                } else {
                    Toast.makeText(MainActivity.this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnList.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListAnggotaActivity.class);
            startActivity(intent);
        });
    }
}
