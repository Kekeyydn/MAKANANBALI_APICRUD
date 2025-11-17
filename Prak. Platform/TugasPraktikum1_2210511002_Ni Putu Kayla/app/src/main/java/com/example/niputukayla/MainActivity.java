package com.example.niputukayla;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import android.graphics.Color;
import android.view.Gravity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Membuat Text
        TextView textView = new TextView(this);
        textView.setText("Hello, Ni Putu Kayla!");
        textView.setTextSize(24); //ukuran font
        textView.setTextColor(ContextCompat.getColor(this, R.color.black)); //import color dari colors.xml
        textView.setGravity(Gravity.CENTER); //supaya textnya di tengah

        //Menampilkan text
        setContentView(textView);
    }
}
