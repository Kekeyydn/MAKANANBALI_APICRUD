package com.example.myintentapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TextView;

public class MoveWithObjectActivity extends AppCompatActivity {

    public static final String EXTRA_PERSON = "extra_person";
    private TextView tvObject;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_move_with_object);

        tvObject = findViewById(R.id.tv_object_received);

        Person mPerson = getIntent().getParcelableExtra(EXTRA_PERSON);
        if (mPerson != null) {
            String text = "Name: " + mPerson.getName() +
                    ", Email: " + mPerson.getEmail() +
                    ", Age: " + mPerson.getAge() +
                    ", Location: " + mPerson.getCity();
            tvObject.setText(text);
        }
    }
}
