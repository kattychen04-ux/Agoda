package com.chen.agoda;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.AppCompatActivity;

public class LoadingActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 3000; // 3 detik

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loading);

        // Animasi loading dots
        animateLoadingDots();

        // Delay dan pindah ke Home Activity
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(LoadingActivity.this, HomeActivity.class);
            startActivity(intent);
            finish(); // Tutup Loading Activity
        }, SPLASH_DURATION);
    }

    private void animateLoadingDots() {
        View[] dots = {
                findViewById(R.id.dot1),
                findViewById(R.id.dot2),
                findViewById(R.id.dot3),
                findViewById(R.id.dot4),
                findViewById(R.id.dot5)
        };

        // Animasi sederhana dengan handler
        final Handler handler = new Handler();
        final long delay = 200;

        for (int i = 0; i < dots.length; i++) {
            final int index = i;
            handler.postDelayed(() -> {
                dots[index].setAlpha(0.3f);
                handler.postDelayed(() -> {
                    dots[index].setAlpha(1.0f);
                }, 150);
            }, i * delay);
        }

        // Ulangi animasi
        handler.postDelayed(() -> animateLoadingDots(), 1500);
    }
}