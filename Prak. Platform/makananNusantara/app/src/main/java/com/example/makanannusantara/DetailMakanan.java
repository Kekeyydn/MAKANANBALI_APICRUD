package com.example.makanannusantara;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailMakanan extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.makanan_detail);

        ImageView imgPhoto = findViewById(R.id.img_detail_photo);
        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvProvinsi = findViewById(R.id.tv_detail_provinsi);
        TextView tvDaerah = findViewById(R.id.tv_detail_daerah);
        TextView tvDetail = findViewById(R.id.tv_detail_desc);

        // Ambil data dari Intent
        String name = getIntent().getStringExtra("name");
        String provinsi = getIntent().getStringExtra("provinsi");
        String daerah = getIntent().getStringExtra("daerah");
        String detail = getIntent().getStringExtra("detail");
        int photo = getIntent().getIntExtra("photo", 0);

        // Tampilkan ke tampilan
        tvName.setText(name);
        tvProvinsi.setText("Provinsi: " + provinsi);
        tvDaerah.setText("Daerah: " + daerah);
        tvDetail.setText(detail);
        Glide.with(this).load(photo).into(imgPhoto);
    }
}
