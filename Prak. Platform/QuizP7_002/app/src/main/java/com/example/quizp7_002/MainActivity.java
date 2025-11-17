package com.example.quizp7_002;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tvName, tvNim, tvProdi, tvClass, tvDescription, tvPersonal;
    Button jadwalButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvName = findViewById(R.id.tv_name);
        tvNim = findViewById(R.id.tv_nim);
        tvProdi = findViewById(R.id.tv_prodi);
        tvClass = findViewById(R.id.tv_class);
        tvDescription = findViewById(R.id.tv_description);
        tvPersonal = findViewById(R.id.tv_personal);
        jadwalButton = findViewById(R.id.btn_jadwal);

        tvName.setText("Nama: Ni Putu Kayla Anandani");
        tvNim.setText("NIM: 2210511002");
        tvProdi.setText("Prodi: Informatika S1");
        tvClass.setText("Kelas: A");

        tvDescription.setText(getString(R.string.deskripsi_profil));

        tvPersonal.setText("Ni Putu Kayla Anandani");

        jadwalButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, JadwalActivity.class);

                // Kiriam data biodata
                intent.putExtra("nama", "Ni Putu Kayla Anandani");
                intent.putExtra("nim", "2210511002");
                intent.putExtra("prodi", "Informatika S1");
                intent.putExtra("kelas", "A");

                // Kirim jadwal (ambil dari strings.xml)
                intent.putExtra("senin", getString(R.string.jadwal_senin));
                intent.putExtra("selasa", getString(R.string.jadwal_selasa));
                intent.putExtra("rabu", getString(R.string.jadwal_rabu));
                intent.putExtra("kamis", getString(R.string.jadwal_kamis));
                intent.putExtra("jumat", getString(R.string.jadwal_jumat));

                startActivity(intent);
            }
        });
    }
}
