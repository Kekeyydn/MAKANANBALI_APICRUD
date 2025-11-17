package com.example.makanannusantara;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView rvMakanan;
    private ArrayList<Makanan> list = new ArrayList<>();
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Makanan Nusantara");
        }

        rvMakanan = findViewById(R.id.rv_makanan);
        rvMakanan.setHasFixedSize(true);

        list.addAll(DataMakanan.getListData());
        showRecyclerList();
    }

    private void showRecyclerList() {
        rvMakanan.setLayoutManager(new LinearLayoutManager(this));
        ListMakananAdapter listMakananAdapter = new ListMakananAdapter(list);
        rvMakanan.setAdapter(listMakananAdapter);
    }

    private void showRecyclerGrid() {
        rvMakanan.setLayoutManager(new GridLayoutManager(this, 2));
        GridMakananAdapter gridMakananAdapter = new GridMakananAdapter(list);
        rvMakanan.setAdapter(gridMakananAdapter);
    }

    private void showRecyclerCardView() {
        rvMakanan.setLayoutManager(new LinearLayoutManager(this));
        CardViewMakananAdapter cardViewMakananAdapter = new CardViewMakananAdapter(list);
        rvMakanan.setAdapter(cardViewMakananAdapter);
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
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Mode List");
            }
            return true;
        } else if (id == R.id.action_grid) {
            showRecyclerGrid();
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Mode Grid");
            }
            return true;
        } else if (id == R.id.action_cardview) {
            showRecyclerCardView();
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Mode Card");
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
