package com.example.kelompokproject.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.kelompokproject.R;
import com.example.kelompokproject.adapter.AnggotaAdapter;
import com.example.kelompokproject.db.DbHelper;
import com.example.kelompokproject.model.Anggota;

import java.util.ArrayList;

public class ListAnggotaActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AnggotaAdapter adapter;
    private ArrayList<Anggota> anggotaList;
    private DbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_anggota);

        recyclerView = findViewById(R.id.rview);
        dbHelper = new DbHelper(this);
        adapter = new AnggotaAdapter(this);

        anggotaList = dbHelper.getAllAnggota();
        adapter.setListAnggota(anggotaList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        anggotaList = dbHelper.getAllAnggota();
        adapter.setListAnggota(anggotaList);
        adapter.notifyDataSetChanged();
    }
}
