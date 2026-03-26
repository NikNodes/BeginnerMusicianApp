package com.example.beginnermusician;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.beginnermusicianapp.R;

public class PianoActivity extends AppCompatActivity {

    MediaPlayer doSound, reSound, miSound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_piano);

        Button doKey = findViewById(R.id.doKey);
        Button reKey = findViewById(R.id.reKey);
        Button miKey = findViewById(R.id.miKey);

        doSound = MediaPlayer.create(this, R.raw.do_sound);
        reSound = MediaPlayer.create(this, R.raw.re_sound);
        miSound = MediaPlayer.create(this, R.raw.mi_sound);

        doKey.setOnClickListener(v -> doSound.start());
        reKey.setOnClickListener(v -> reSound.start());
        miKey.setOnClickListener(v -> miSound.start());
    }
}