package com.example.utsplatform_002;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tvJudulHeader, tvDeskripsi, tvNamaHobby, tvFrekuensi, tvTempat, tvDataPribadi;
    ImageView imgHobby;
    Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hubungkan komponen
        tvJudulHeader = findViewById(R.id.tv_judul_header);
        tvDeskripsi = findViewById(R.id.tv_deskripsi_hobby);
        tvNamaHobby = findViewById(R.id.tv_nama_hobby);
        tvFrekuensi = findViewById(R.id.tv_frekuensi);
        tvTempat = findViewById(R.id.tv_tempat);
        tvDataPribadi = findViewById(R.id.tv_data_pribadi);
        imgHobby = findViewById(R.id.img_hobby);
        btnNext = findViewById(R.id.btn_next);

        // Ambil data dari Intent (dikirim oleh Splash)
        Intent intent = getIntent();
        String judul = intent.getStringExtra("judul");
        String deskripsi = intent.getStringExtra("deskripsi");
        String namaHobby = intent.getStringExtra("nama_hobby");
        String frekuensi = intent.getStringExtra("frekuensi");
        String tempat = intent.getStringExtra("tempat");
        String dataPribadi = intent.getStringExtra("data_pribadi");
        int gambarHobby = intent.getIntExtra("gambar_hobby", R.drawable.hobby);

        // Tampilkan data ke UI
        tvJudulHeader.setText(judul);
        tvDeskripsi.setText(deskripsi);
        tvNamaHobby.setText("Nama Hobby: " + namaHobby);
        tvFrekuensi.setText("Berapa kali dalam seminggu: " + frekuensi);
        tvTempat.setText("Tempat biasa melakukan: " + tempat);
        tvDataPribadi.setText(dataPribadi);
        imgHobby.setImageResource(gambarHobby);


        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, ImpianActivity.class);

                intent.putExtra("deskripsi",
                        "Setelah lulus kuliah, saya ingin menjadi seorang Quality Assurance (QA) Engineer. "
                                + "Profesi ini berperan penting dalam memastikan bahwa setiap perangkat lunak yang dikembangkan "
                                + "berjalan dengan baik, bebas dari bug, dan memberikan pengalaman terbaik bagi pengguna. "
                                + "Sebagai QA Engineer, saya akan melakukan pengujian manual maupun otomatis, "
                                + "menganalisis hasil pengujian, serta berkolaborasi dengan tim developer untuk memperbaiki kesalahan yang ditemukan. "
                                + "Saya tertarik pada profesi ini karena memerlukan ketelitian tinggi, kemampuan berpikir kritis, "
                                + "dan tanggung jawab besar dalam menjaga kualitas produk teknologi."
                );
                intent.putExtra("profesi", "Quality Assurance Engineer");
                intent.putExtra("lokasi", "Perusahaan Teknologi di Jakarta (BUMN kaya Mandiri misalnya)");
                intent.putExtra("keunikan", "Berperan langsung dalam menjaga kualitas aplikasi dan memastikan produk bebas dari bug sebelum digunakan oleh pengguna.");
                intent.putExtra("gambar_profesi", R.drawable.qa_engineer);
                startActivity(intent);
            }
        });
    }
}
