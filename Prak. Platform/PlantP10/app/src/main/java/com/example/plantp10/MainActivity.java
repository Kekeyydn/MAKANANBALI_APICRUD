package com.example.plantp10;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView daftarRecyclerView;
    TanamanAdapter adapter;
    List<Tanaman> daftarTanaman;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        daftarRecyclerView = findViewById(R.id.recyclerViewTanaman);
        daftarRecyclerView.setHasFixedSize(true);

        daftarTanaman = new ArrayList<>();
        daftarTanaman.add(new Tanaman("Monstera", "Tanaman daun besar berpola unik.", R.drawable.monstera));
        daftarTanaman.add(new Tanaman("Lidah Mertua", "Tanaman penyaring udara yang kuat.", R.drawable.lidah_mertua));
        daftarTanaman.add(new Tanaman("Sirih Gading", "Tanaman merambat dengan daun hijau cerah.", R.drawable.sirih_gading));
        daftarTanaman.add(new Tanaman("Kaktus Mini", "Tanaman berduri kecil, mudah dirawat.", R.drawable.kaktus));
        daftarTanaman.add(new Tanaman("Peace Lily", "Bunga putih lembut penyegar udara.", R.drawable.peace_lily));
        daftarTanaman.add(new Tanaman("Aglaonema", "Tanaman hias berdaun merah-hijau menarik.", R.drawable.aglaonema));
        daftarTanaman.add(new Tanaman("Calathea", "Tanaman berpola daun unik dengan warna ungu di bawah daun.", R.drawable.calathea));
        daftarTanaman.add(new Tanaman("Suplir", "Tanaman pakis lembut untuk ruangan lembap.", R.drawable.suplir));
        daftarTanaman.add(new Tanaman("Euphorbia", "Tanaman sukulen unik, mudah dirawat.", R.drawable.euphorbia));
        daftarTanaman.add(new Tanaman("Pilea", "Tanaman kecil dengan daun bulat menarik.", R.drawable.pilea));
        daftarTanaman.add(new Tanaman("Sri Rejeki", "Tanaman berdaun hijau mengkilap, pembawa keberuntungan.", R.drawable.srirejeki));
        daftarTanaman.add(new Tanaman("ZZ Plant", "Tanaman hijau tahan banting untuk indoor.", R.drawable.zzplant));

        showRecyclerList(); // Default tampilan
    }

    private void showRecyclerList() {
        daftarRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TanamanAdapter(daftarTanaman, this, 1);
        daftarRecyclerView.setAdapter(adapter);
        getSupportActionBar().setTitle("Mode List");
    }

    private void showRecyclerGrid() {
        daftarRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new TanamanAdapter(daftarTanaman, this, 2);
        daftarRecyclerView.setAdapter(adapter);
        getSupportActionBar().setTitle("Mode Grid");
    }

    private void showRecyclerCardView() {
        daftarRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TanamanAdapter(daftarTanaman, this, 3);
        daftarRecyclerView.setAdapter(adapter);
        getSupportActionBar().setTitle("Mode CardView");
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
            showRecyclerList();
        } else if (id == R.id.action_grid) {
            showRecyclerGrid();
        } else if (id == R.id.action_cardview) {
            showRecyclerCardView();
        }
        return true;
    }
}
