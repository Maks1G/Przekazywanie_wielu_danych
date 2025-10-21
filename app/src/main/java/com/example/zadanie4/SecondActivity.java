package com.example.zadanie4;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    TextView textViewSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textViewSummary = findViewById(R.id.textViewSummary);

        String name = getIntent().getStringExtra("name");
        int age = getIntent().getIntExtra("age", 0);

        textViewSummary.setText("Imię: " + name + "\nWiek: " + age);
    }
}
