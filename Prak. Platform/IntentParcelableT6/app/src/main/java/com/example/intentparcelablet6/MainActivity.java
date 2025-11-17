package com.example.intentparcelablet6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_RESEP = "extra_resep";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Header
        ImageView ivHeader = findViewById(R.id.iv_header);
        ivHeader.setImageResource(R.drawable.resep);

        // Resep Ayam Goreng Kipas
        Button btnAyam = findViewById(R.id.btn_ayam);
        btnAyam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bahan =
                        "• 500 gram paha ayam\n" +
                                "• 7 siung bawang putih, haluskan\n" +
                                "• 7 siung bawang merah, haluskan\n" +
                                "• 2 batang serai, geprek\n" +
                                "• Lada bubuk secukupnya\n" +
                                "• Garam secukupnya\n" +
                                "• Kunyit bubuk secukupnya\n" +
                                "• Tepung maizena secukupnya\n" +
                                "• 1 butir putih telur, kocok lepas\n" +
                                "• Minyak untuk menggoreng";

                String langkah =
                        "1. Cuci bersih ayam, lalu keringkan.\n" +
                                "2. Belah paha ayam hingga membentuk kipas lebar.\n" +
                                "3. Bumbui ayam dengan bawang merah, bawang putih, lada, garam, dan kunyit.\n" +
                                "4. Tambahkan putih telur, aduk rata.\n" +
                                "5. Simpan di kulkas 15 menit.\n" +
                                "6. Lumuri ayam dengan tepung maizena.\n" +
                                "7. Goreng hingga setengah matang, angkat.\n" +
                                "8. Goreng kembali hingga kecokelatan.\n" +
                                "9. Angkat dan tiriskan.\n" +
                                "10. Ayam goreng kipas siap disajikan.";

                Resep resep = new Resep(
                        "Ayam Goreng Kipas",
                        bahan,
                        langkah,
                        R.drawable.ayamgorengkipas
                );

                Intent intent = new Intent(MainActivity.this, DetailResepActivity.class);
                intent.putExtra(EXTRA_RESEP, resep);
                startActivity(intent);
            }
        });

        // Resep Nasi Daun Jeruk
        Button btnNasi = findViewById(R.id.btn_nasi);
        btnNasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bahan =
                        "• 300 gram beras (2 cup nasi)\n" +
                                "• 15 lembar daun jeruk, iris tipis\n" +
                                "• 1 buah santan kemasan 60 ml\n" +
                                "• 1 batang serai, geprek\n" +
                                "• 3 sdm teri medan goreng (opsional)\n" +
                                "• 5 cabai rawit merah, iris tipis (opsional)\n" +
                                "• Air sesuai takaran rice cooker\n" +
                                "• 1 sdt garam\n" +
                                "• 1/2 sdt penyedap";

                String langkah =
                        "1. Cuci beras seperti biasa.\n" +
                                "2. Masukkan semua bahan ke dalam rice cooker, aduk rata.\n" +
                                "3. Masak nasi. Saat setengah matang, aduk rata kembali.\n" +
                                "4. Tutup rice cooker, biarkan matang sempurna.\n" +
                                "5. Sajikan hangat.";

                Resep resep = new Resep(
                        "Nasi Daun Jeruk",
                        bahan,
                        langkah,
                        R.drawable.nasidaunjeruk
                );

                Intent intent = new Intent(MainActivity.this, DetailResepActivity.class);
                intent.putExtra(EXTRA_RESEP, resep);
                startActivity(intent);
            }
        });

        // Resep Kwetiaw Goreng
        Button btnKwetiaw = findViewById(R.id.btn_kwetiaw);
        btnKwetiaw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bahan =
                        "• 1 bungkus kwetiau kering\n" +
                                "• 3 buah sosis, potong serong\n" +
                                "• 1 butir telur\n" +
                                "• 3 siung bawang merah, iris tipis\n" +
                                "• 2 siung bawang putih, iris tipis\n" +
                                "• 1 sdm minyak wijen\n" +
                                "• 1 sdm kecap asin\n" +
                                "• Kecap manis secukupnya\n" +
                                "• 2 sdm saus tiram\n" +
                                "• Garam secukupnya\n" +
                                "• Kaldu jamur secukupnya\n" +
                                "• 1 batang daun bawang, iris tipis\n" +
                                "• Air secukupnya";

                String langkah =
                        "1. Rebus kwetiau hingga setengah matang, tiriskan.\n" +
                                "2. Panaskan minyak, tumis bawang merah, bawang putih, dan sosis.\n" +
                                "3. Masukkan telur, orak-arik.\n" +
                                "4. Masukkan kwetiau, beri air, saus tiram, kecap asin, minyak wijen, kecap manis, garam, dan kaldu jamur.\n" +
                                "5. Aduk rata hingga matang.\n" +
                                "6. Tambahkan daun bawang, aduk sebentar, matikan kompor.\n" +
                                "7. Kwetiau goreng siap disajikan.";

                Resep resep = new Resep(
                        "Kwetiaw Goreng",
                        bahan,
                        langkah,
                        R.drawable.kwetiawgoreng
                );

                Intent intent = new Intent(MainActivity.this, DetailResepActivity.class);
                intent.putExtra(EXTRA_RESEP, resep);
                startActivity(intent);
            }
        });
    }
}
