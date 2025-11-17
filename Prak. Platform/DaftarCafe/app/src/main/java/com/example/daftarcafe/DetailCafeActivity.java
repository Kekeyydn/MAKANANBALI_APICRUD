package com.example.daftarcafe;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailCafeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_cafe);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Detail Café");
        }

        ImageView imgPhoto = findViewById(R.id.img_detail_photo);
        TextView tvName = findViewById(R.id.tv_detail_name);
        TextView tvLocation = findViewById(R.id.tv_detail_location);
        TextView tvDescription = findViewById(R.id.tv_detail_description);
        TextView tvPrice = findViewById(R.id.tv_detail_price);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            imgPhoto.setImageResource(extras.getInt("photo"));
            tvName.setText(extras.getString("name"));
            tvLocation.setText(extras.getString("location"));
            tvDescription.setText(extras.getString("description"));
            tvPrice.setText("Harga: " + extras.getString("price"));
        }
    }
}
