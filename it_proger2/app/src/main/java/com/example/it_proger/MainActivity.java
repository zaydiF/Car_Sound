package com.example.it_proger;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private ImageButton car_dodge, car_granta;
    private MediaPlayer dodgeSound, grantaSound;
    private Button stopButton; // Добавляем кнопку остановки

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        car_dodge = findViewById(R.id.car_dodge);
        car_granta = findViewById(R.id.car_granta);
        stopButton = findViewById(R.id.stop_button); // Находим кнопку остановки по ID

        dodgeSound = MediaPlayer.create(this, R.raw.dodge);
        grantaSound = MediaPlayer.create(this, R.raw.granta);

        car_dodge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                soundPlayButton(dodgeSound, grantaSound);
            }
        });

        car_granta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                soundPlayButton(grantaSound, dodgeSound);
            }
        });

        // Добавляем обработчик для кнопки остановки
        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopAllSounds();
            }
        });
    }

    private void soundPlayButton(MediaPlayer sound1, MediaPlayer sound2) {
        if (sound1.isPlaying()) {
            sound1.pause();
            sound1.seekTo(0);
            sound1.setLooping(false);
        }

        if(sound2.isPlaying()){
            sound2.pause();
            sound2.seekTo(0);
            sound2.setLooping(false);
        }

        sound1.start();
        sound1.setLooping(true);
    }

    // Новый метод для остановки всех звуков
    private void stopAllSounds() {
        if (dodgeSound != null && dodgeSound.isPlaying()) {
            dodgeSound.pause();
            dodgeSound.seekTo(0);
            dodgeSound.setLooping(false);
        }

        if (grantaSound != null && grantaSound.isPlaying()) {
            grantaSound.pause();
            grantaSound.seekTo(0);
            grantaSound.setLooping(false);
        }
    }

    // Также рекомендуется добавить освобождение ресурсов
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dodgeSound != null) {
            dodgeSound.release();
            dodgeSound = null;
        }
        if (grantaSound != null) {
            grantaSound.release();
            grantaSound = null;
        }
    }
}