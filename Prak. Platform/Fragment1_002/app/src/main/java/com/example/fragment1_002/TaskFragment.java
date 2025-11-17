package com.example.fragment1_002;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.ArrayList;

public class TaskFragment extends Fragment {

    private ArrayList<String> daftarTugas;
    private ArrayAdapter<String> adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_task, container, false);

        EditText etTask = view.findViewById(R.id.etTask);
        Button btnAdd = view.findViewById(R.id.btnAdd);
        ListView lvTasks = view.findViewById(R.id.lvTasks);

        daftarTugas = new ArrayList<>();
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, daftarTugas);
        lvTasks.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String tugas = etTask.getText().toString();
            if (!tugas.isEmpty()) {
                daftarTugas.add(tugas);
                adapter.notifyDataSetChanged();
                etTask.setText("");
            } else {
                Toast.makeText(getContext(), "Tugas tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
