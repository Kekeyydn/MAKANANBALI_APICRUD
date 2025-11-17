package com.example.fragment2_002;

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
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView tvDate = view.findViewById(R.id.tvDate);
        TextView tvMessage = view.findViewById(R.id.tvMessage);

        String today = new SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault()).format(new Date());
        tvDate.setText(today);
        tvMessage.setText("Hai Kayla 🌸\nBagaimana perasaanmu hari ini?");

        return view;
    }
}
