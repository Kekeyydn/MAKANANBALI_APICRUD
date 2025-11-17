package com.example.p6tugasniputu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_PERSON = "extra_person";

    private TextView tvNamaLengkap;
    private Button btnLihatBiodata;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvNamaLengkap = findViewById(R.id.tv_nama_lengkap);
        btnLihatBiodata = findViewById(R.id.btn_lihat_biodata);

        tvNamaLengkap.setText("Ni Putu Kayla Anandani");

        btnLihatBiodata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Person person = new Person();
                person.setName("Ni Putu Kayla");
                person.setNim("2210511002");
                person.setAddress("Bintaro Sektor 2, Tangerang Selatan");
                person.setHobby("Berenang, bermain alat musik tradisional, travelling");
                person.setCitacita("Dokter (dulunya), Programmer Hebat!");

                Intent intent = new Intent(MainActivity.this, BiodataActivity.class);
                intent.putExtra(EXTRA_PERSON, person);
                startActivity(intent);
            }
        });
    }
}
