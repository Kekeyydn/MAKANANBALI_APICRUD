package com.example.fragment2_002;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class HistoryFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        ListView lvMood = view.findViewById(R.id.lvMood);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                R.layout.item_mood, R.id.tvMoodItem, MoodFragment.moodHistory);
        lvMood.setAdapter(adapter);

        return view;
    }
}
