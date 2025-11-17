package com.example.intentpojot6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_MUSIK = "extra_musik";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnMusik1 = findViewById(R.id.btn_lagu1);
        Button btnMusik2 = findViewById(R.id.btn_lagu2);
        Button btnMusik3 = findViewById(R.id.btn_lagu3);

        btnMusik1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Musik musik = new Musik(
                        "Birds of a Feather",
                        "Billie Eilish",
                        "3:30",
                        "Pop",
                        "https://www.youtube.com/watch?v=V9PVRfjEBTI&list=RDV9PVRfjEBTI&start_radio=1"
                );
                goToDetail(musik);
            }
        });

        btnMusik2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Musik musik = new Musik(
                        "Style",
                        "Taylor Swift",
                        "3:51",
                        "Pop",
                        "https://www.youtube.com/watch?v=-CmadmM5cOk&list=RD-CmadmM5cOk&start_radio=1"
                );
                goToDetail(musik);
            }
        });

        btnMusik3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Musik musik = new Musik(
                        "Tabola Bale",
                        "Silet Open Up (feat. Jacson Zeran, Juan Reza & Diva Aurel)",
                        "4:34",
                        "Pop",
                        "https://www.youtube.com/watch?v=F0d8JJUNkqo&list=RDF0d8JJUNkqo&start_radio=1"
                );
                goToDetail(musik);
            }
        });
    }

    private void goToDetail(Musik musik) {
        Intent intent = new Intent(MainActivity.this, DetailMusikActivity.class);
        intent.putExtra(EXTRA_MUSIK, musik);
        startActivity(intent);
    }
}
