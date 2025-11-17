package com.example.p9fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

public class DetailCategoryFragment extends Fragment implements View.OnClickListener {

    // konstanta publik untuk key Bundle
    public static final String EXTRA_NAME = "extra_name";

    private TextView tvCategoryName;
    private TextView tvCategoryDescription;
    private Button btnProfile;
    private Button btnShowDialog;

    // field untuk menyimpan deskripsi yang dikirim dari fragment pemanggil
    private String description;

    public DetailCategoryFragment() {
        // Required empty public constructor
    }

    // setter agar fragment pemanggil bisa menyetel deskripsi
    public void setDescription(String description) {
        this.description = description;
    }

    // getter jika diperlukan
    public String getDescription() {
        return description;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_detail_category, container, false);

        tvCategoryName = view.findViewById(R.id.tv_category_name);
        tvCategoryDescription = view.findViewById(R.id.tv_category_description);
        btnProfile = view.findViewById(R.id.btn_profile);
        btnShowDialog = view.findViewById(R.id.btn_show_dialog);

        btnProfile.setOnClickListener(this);
        btnShowDialog.setOnClickListener(this);

        return view;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        // ambil data dari arguments jika ada
        if (getArguments() != null) {
            String categoryName = getArguments().getString(EXTRA_NAME);
            tvCategoryName.setText(categoryName);
        }

        // set deskripsi yang sebelumnya diset melalui setDescription(...)
        if (description != null) {
            tvCategoryDescription.setText(description);
        } else {
            tvCategoryDescription.setText("");
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btn_profile) {
            // contoh aksi: tampilkan Toast (ganti sesuai kebutuhan)
            Toast.makeText(getActivity(), "Profil: Ni Putu Kayla Anandani", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.btn_show_dialog) {
            // contoh menampilkan dialog opsi (jika kamu punya OptionDialogFragment)
            OptionDialogFragment dialog = new OptionDialogFragment();
            dialog.setOnOptionDialogListener(text ->
                    Toast.makeText(getActivity(), text, Toast.LENGTH_SHORT).show()
            );
            FragmentManager fm = getChildFragmentManager();
            dialog.show(fm, OptionDialogFragment.class.getSimpleName());
        }
    }
}
