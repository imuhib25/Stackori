package com.intisarmuhib.stackori;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView progressText;
    private int progressStatus = 0;
    private Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        progressBar = findViewById(R.id.initializationProgress);
        progressText = findViewById(R.id.progressPercentage);

        // Start progress animation
        new Thread(() -> {
            while (progressStatus < 100) {
                progressStatus += 1;
                // Update the progress bar and display the current value in the text view
                handler.post(() -> {
                    progressBar.setProgress(progressStatus);
                    progressText.setText(progressStatus + "%");
                });
                try {
                    // Sleep for 30 milliseconds to simulate a slow process
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            
            // After progress reaches 100%, start OnboardingActivity
            startActivity(new Intent(SplashActivity.this, OnboardingActivity.class));
            finish();
        }).start();
    }
}