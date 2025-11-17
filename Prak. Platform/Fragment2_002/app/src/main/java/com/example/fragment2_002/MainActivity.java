package com.example.fragment2_002;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new HomeFragment()).commit();

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected = null;
            if (item.getItemId() == R.id.nav_home) selected = new HomeFragment();
            else if (item.getItemId() == R.id.nav_mood) selected = new MoodFragment();
            else if (item.getItemId() == R.id.nav_history) selected = new HistoryFragment();

            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, selected).commit();
            return true;
        });
    }
}
