package com.example.fragment1_002;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Hubungkan ke file XML fragment_home
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvWelcome = view.findViewById(R.id.tvWelcome);
        TextView tvDate = view.findViewById(R.id.tvDate);
        TextView tvMotivation = view.findViewById(R.id.tvMotivation);

        // Ubah teks dinamis
        tvWelcome.setText("Selamat Datang di My Daily Planner!");
        String date = new SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault()).format(new Date());
        tvDate.setText("Tanggal: " + date);

        tvMotivation.setText("Semangat menjalani hari ini, Kayla 🌿");

        return view;
    }
}
