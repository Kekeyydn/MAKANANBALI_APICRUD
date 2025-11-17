package com.example.utsplatform_002;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class Splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Timer 5 detik sebelum masuk MainActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Kirim data Hobby ke MainActivity lewat Intent
                Intent intent = new Intent(Splash.this, MainActivity.class);
                intent.putExtra("judul", "Hobby Saya");
                intent.putExtra("deskripsi",
                        "Saya sangat menyukai bermain alat musik tradisional karena bisa melestarikan budaya sekaligus menyalurkan ekspresi melalui suara yang khas. " +
                                "Keunikannya, setiap alat musik memiliki karakter bunyi yang unik dan berbeda. " +
                                "Dengan bermain alat musik, kita dapat belajar kesabaran serta kekompakan juga.");
                intent.putExtra("nama_hobby", "Bermain Alat Musik Tradisional");
                intent.putExtra("frekuensi", "1 kali dalam seminggu");
                intent.putExtra("tempat", "Sanggar seni atau rumah atau pura (tergantung pelatih)");
                intent.putExtra("data_pribadi", "Ni Putu Kayla Anandani\nMahasiswi Informatika UPNVJ");
                intent.putExtra("gambar_hobby", R.drawable.hobby);

                startActivity(intent);
                finish();
            }
        }, 5000); // 5000 ms = 5 detik
    }
}
