package com.example.a002_t9fragment;

import android.app.AlertDialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

public class InfoFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_info, container, false);

        Button btnSarjana = view.findViewById(R.id.btnSarjana);
        Button btnKelompok = view.findViewById(R.id.btnKelompok);

        // Tombol 1: Pilihan Sarjana
        btnSarjana.setOnClickListener(v -> showSarjanaDialog());

        // Tombol 2: Pilihan Kelompok
        btnKelompok.setOnClickListener(v -> showKelompokDialog());

        return view;
    }

    private void showSarjanaDialog() {
        String[] options = {"Sarjana Informatika", "Sarjana Sistem Informasi"};
        final int[] selectedItem = {-1};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Pilih Program Sarjana:");
        builder.setSingleChoiceItems(options, -1, (dialog, which) -> selectedItem[0] = which);
        builder.setPositiveButton("PILIH", (dialog, which) -> {
            if (selectedItem[0] != -1) {
                Toast.makeText(requireContext(),
                        "Kamu memilih: " + options[selectedItem[0]],
                        Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("TUTUP", (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private void showKelompokDialog() {
        String[] groups = new String[14];
        for (int i = 0; i < 14; i++) groups[i] = "Kelompok " + (i + 1);
        final int[] selectedItem = {-1};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Pilih Kelompok Projek:");
        builder.setSingleChoiceItems(groups, -1, (dialog, which) -> selectedItem[0] = which);
        builder.setPositiveButton("PILIH", (dialog, which) -> {
            if (selectedItem[0] != -1) {
                Toast.makeText(requireContext(),
                        "Kamu di " + groups[selectedItem[0]],
                        Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("TUTUP", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}
