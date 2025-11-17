package com.example.fragment2_002;

import android.app.AlertDialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import java.util.ArrayList;

public class MoodFragment extends Fragment {

    public static ArrayList<String> moodHistory = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mood, container, false);

        Button btnSelectMood = view.findViewById(R.id.btnSelectMood);
        Button btnShowHistory = view.findViewById(R.id.btnShowHistory);

        btnSelectMood.setOnClickListener(v -> showMoodDialog());
        btnShowHistory.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Buka tab Riwayat untuk melihat mood kamu 💖", Toast.LENGTH_SHORT).show());

        return view;
    }

    private void showMoodDialog() {
        String[] moods = {"😊 Senang", "😐 Biasa Saja", "😞 Sedih", "😡 Kesal", "😴 Lelah"};
        final int[] selectedItem = {-1};

        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Pilih Mood Hari Ini 💕");
        builder.setSingleChoiceItems(moods, -1, (dialog, which) -> selectedItem[0] = which);

        builder.setPositiveButton("SIMPAN", (dialog, which) -> {
            if (selectedItem[0] != -1) {
                moodHistory.add(moods[selectedItem[0]]);
                Toast.makeText(requireContext(), "Mood disimpan: " + moods[selectedItem[0]], Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(requireContext(), "Pilih mood dulu ya 💬", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("BATAL", (dialog, which) -> dialog.dismiss());
        builder.show();
    }
}
