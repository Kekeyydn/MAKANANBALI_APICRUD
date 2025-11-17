package com.example.prak10_002;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.DividerItemDecoration;


import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView textKosong;
    AnggotaAdapter adapter;
    List<Anggota> daftarAnggota;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView = findViewById(R.id.recyclerViewAnggota);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        DividerItemDecoration divider = new DividerItemDecoration(this, DividerItemDecoration.VERTICAL);
        recyclerView.addItemDecoration(divider);

        daftarAnggota = new ArrayList<>();

        daftarAnggota.add(new Anggota(
                "Ni Putu Kayla Anandani",
                "Lahir di Jakarta, 27 Desember 2004.\n" +
                        "Anak pertama.\n" +
                        "Alamat: Jalan Cempaka Raya.\n" +
                        "Hobi: Main alat musik tradisional, travelling.\n" +
                        "Cita-cita: QA, jadi kaya, banyak uang, masuk surga.",
                R.drawable.kayla));

        daftarAnggota.add(new Anggota(
                "Muhammad Azkal Azkia",
                "Lahir di Jakarta, 24 April 2004.\n" +
                        "Anak pertama.\n" +
                        "Alamat: Jalan Duri Permai Raya.\n" +
                        "Hobi: Jalan-jalan.\n" +
                        "Cita-cita: Kaya raya dan masuk sorga.",
                R.drawable.azkal));

        daftarAnggota.add(new Anggota(
                "Nadya Nurasia Koimah",
                "Lahir di Bogor, 16 Agustus 2004.\n" +
                        "Anak pertama.\n" +
                        "Alamat: Griya Bukit Jaya.\n" +
                        "Hobi: Jalan-jalan juga.\n" +
                        "Cita-cita: Hidup kaya, berkah dunia akhirat.",
                R.drawable.nadya));

        daftarAnggota.add(new Anggota(
                "Arif Wirawan",
                "Lahir di Jakarta, 29 November 2003.\n" +
                        "Anak kedua.\n" +
                        "Alamat: Jalan Cinere Raya.\n" +
                        "Hobi: Tidur.\n" +
                        "Cita-cita: Jadi juragan tempat pemancingan.",
                R.drawable.arif));

        adapter = new AnggotaAdapter(daftarAnggota, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_list) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setVisibility(View.VISIBLE);
            return true;
        } else if (id == R.id.action_grid || id == R.id.action_cardview) {
            recyclerView.setVisibility(View.GONE); // sembunyikan daftar
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

}
