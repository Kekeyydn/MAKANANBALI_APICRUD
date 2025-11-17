package com.example.p9fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

public class CategoryFragment extends Fragment {

    Button btnNama;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);

        btnNama = view.findViewById(R.id.btn_nama);
        btnNama.setOnClickListener(v -> {
            // Pindah ke halaman kedua
            DetailCategoryFragment detailFragment = new DetailCategoryFragment();
            ((MainActivity) requireActivity()).loadFragment(detailFragment);
        });

        return view;
    }
}
