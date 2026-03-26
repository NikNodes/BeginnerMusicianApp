package com.example.beginnermusician;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.beginnermusicianapp.R;

public class ScaleActivity extends AppCompatActivity {

    MediaPlayer scale;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scale);

        Button cMajor = findViewById(R.id.cMajor);

        cMajor.setOnClickListener(v -> {
            scale = MediaPlayer.create(this, R.raw.c_major);
            scale.start();
        });
    }
}