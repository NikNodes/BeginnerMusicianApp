package com.example.beginnermusician;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.beginnermusicianapp.R;

public class MainActivity extends AppCompatActivity {

    Button pianoBtn, scaleBtn, progressBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pianoBtn = findViewById(R.id.pianoBtn);
        scaleBtn = findViewById(R.id.scaleBtn);
        progressBtn = findViewById(R.id.progressBtn);

        pianoBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, com.example.beginnermusician.PianoActivity.class)));

        scaleBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, com.example.beginnermusician.ScaleActivity.class)));

        progressBtn.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, com.example.beginnermusician.ProgressActivity.class)));
    }
}