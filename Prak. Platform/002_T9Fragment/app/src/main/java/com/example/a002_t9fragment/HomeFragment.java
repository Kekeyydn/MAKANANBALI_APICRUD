package com.example.a002_t9fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        Button btnNama = view.findViewById(R.id.btnNama);
        Button btnMataKuliah = view.findViewById(R.id.btnMataKuliah);

        // Tombol ke DetailFragment
        btnNama.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new DetailFragment())
                        .addToBackStack(null)
                        .commit());

        // Tombol ke InfoFragment
        btnMataKuliah.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, new InfoFragment())
                        .addToBackStack(null)
                        .commit());

        return view;
    }
}
