package com.example.a002_t9fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class DetailFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        TextView tvDetail = view.findViewById(R.id.tvDetail);
        tvDetail.setText("Halo, saya Ni Putu Kayla Anandani 💙\nMahasiswi Informatika UPN Veteran Jakarta.");

        return view;
    }
}
