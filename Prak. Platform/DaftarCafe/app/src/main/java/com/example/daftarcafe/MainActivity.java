package com.example.daftarcafe;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvCafe;
    private ArrayList<Cafe> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Café di Cinere & Fatmawati");
        }

        rvCafe = findViewById(R.id.rv_cafe);
        rvCafe.setHasFixedSize(true);

        list.addAll(CafeData.getListData());
        showRecyclerGrid();
    }

    private void showRecyclerGrid() {
        rvCafe.setLayoutManager(new GridLayoutManager(this, 2));
        GridCafeAdapter gridCafeAdapter = new GridCafeAdapter(list);
        rvCafe.setAdapter(gridCafeAdapter);
    }
}
