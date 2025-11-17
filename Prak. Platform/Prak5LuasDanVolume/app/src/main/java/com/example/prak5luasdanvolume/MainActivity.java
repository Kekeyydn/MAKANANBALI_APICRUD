package com.example.prak5luasdanvolume;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnJajarGenjang, btnPersegiPanjang, btnTabung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnJajarGenjang = findViewById(R.id.btn_jajargenjang);
        btnPersegiPanjang = findViewById(R.id.btn_persegi_panjang);
        btnTabung = findViewById(R.id.btn_tabung);

        btnJajarGenjang.setOnClickListener(this);
        btnPersegiPanjang.setOnClickListener(this);
        btnTabung.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        int id = v.getId();

        if (id == R.id.btn_jajargenjang) {
            startActivity(new Intent(MainActivity.this, JajarGenjangActivity.class));
        } else if (id == R.id.btn_persegi_panjang) {
            startActivity(new Intent(MainActivity.this, PersegiPanjangActivity.class));
        } else if (id == R.id.btn_tabung) {
            startActivity(new Intent(MainActivity.this, TabungActivity.class));
        }
    }
}