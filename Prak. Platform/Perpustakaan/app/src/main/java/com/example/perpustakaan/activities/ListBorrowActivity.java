package com.example.perpustakaan.activities;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.perpustakaan.R;
import com.example.perpustakaan.adapter.BorrowAdapter;
import com.example.perpustakaan.db.DbHelper;
import com.example.perpustakaan.model.Borrow;

import java.util.ArrayList;

public class ListBorrowActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BorrowAdapter adapter;
    private DbHelper dbHelper;
    private ArrayList<Borrow> borrowList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_borrow);

        recyclerView = findViewById(R.id.rview);
        dbHelper = new DbHelper(this);
        adapter = new BorrowAdapter(this);

        borrowList = dbHelper.getAllBorrows();
        adapter.setList(borrowList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        borrowList = dbHelper.getAllBorrows();
        adapter.setList(borrowList);
        adapter.notifyDataSetChanged();
    }
}
