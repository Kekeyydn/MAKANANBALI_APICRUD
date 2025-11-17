package com.example.a002_uts;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import de.hdodenhof.circleimageview.CircleImageView;

public class MakananFavoriteActivity extends AppCompatActivity {

    TextView tvNamaMakanan, tvAsalMakanan, tvHargaMakanan, tvDeskripsiMakanan, tvDataPribadi;
    ImageView imgMakanan;
    CircleImageView imgProfil;
    Button btnLihatDestinasi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_makanan_favorite);

        // Inisialisasi view
        tvNamaMakanan = findViewById(R.id.tv_nama_makanan);
        tvAsalMakanan = findViewById(R.id.tv_asal_makanan);
        tvHargaMakanan = findViewById(R.id.tv_harga_makanan);
        tvDeskripsiMakanan = findViewById(R.id.tv_deskripsi_makanan);
        imgMakanan = findViewById(R.id.img_makanan);
        imgProfil = findViewById(R.id.img_profil_pribadi);
        btnLihatDestinasi = findViewById(R.id.btn_lihat_destinasi);
        tvDataPribadi = findViewById(R.id.tv_data_pribadi);

        // Isi data langsung di kode (bukan dari strings.xml)
        String namaMakanan = "Ketoprak";
        String asalMakanan = "Cirebon";
        String hargaMakanan = "Rp15.000 - Rp25.000/porsi";
        String deskripsiMakanan = "Ketoprak terdiri dari ketupat, tahu, bihun, toge, dan disiram bumbu kacang. Aku suka karena rasa bumbu kacangnya khas dan segar.";

        // Set ke tampilan
        tvNamaMakanan.setText("Nama Makanan: " + namaMakanan);
        tvAsalMakanan.setText("Asal Makanan: " + asalMakanan);
        tvHargaMakanan.setText("Harga: " + hargaMakanan);
        tvDeskripsiMakanan.setText(deskripsiMakanan);

        String dataPribadi = getString(R.string.data_pribadi);
        tvDataPribadi.setText(dataPribadi);

        // Tombol untuk ke halaman Destinasi
        btnLihatDestinasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakananFavoriteActivity.this, DestinasiImpianActivity.class);

                // Ambil data dari strings.xml
                String namaDestinasi = getString(R.string.nama_destinasi);
                String lokasiDestinasi = getString(R.string.lokasi_destinasi);
                String keunikanDestinasi = getString(R.string.keunikan_destinasi);

                // Kirim data lewat Intent
                intent.putExtra("nama_destinasi", namaDestinasi);
                intent.putExtra("lokasi_destinasi", lokasiDestinasi);
                intent.putExtra("keunikan_destinasi", keunikanDestinasi);

                startActivity(intent);
            }
        });
    }
}
