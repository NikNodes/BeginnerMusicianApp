package com.example.beginnermusician;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.beginnermusicianapp.R;

public class ProgressActivity extends AppCompatActivity {

    TextView progressText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        progressText = findViewById(R.id.progressText);

        SharedPreferences prefs = getSharedPreferences("MusicApp", MODE_PRIVATE);
        int practice = prefs.getInt("practice", 0);

        progressText.setText("Practice Count: " + practice);
    }
}