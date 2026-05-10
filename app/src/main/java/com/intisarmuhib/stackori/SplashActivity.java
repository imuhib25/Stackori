package com.intisarmuhib.stackori;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;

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
            
            // Check if onboarding is complete
            SharedPreferences preferences = getSharedPreferences("stackori_prefs", MODE_PRIVATE);
            boolean isOnboardingComplete = preferences.getBoolean("onboarding_complete", false);

            Intent intent;
            if (!isOnboardingComplete) {
                intent = new Intent(SplashActivity.this, OnboardingActivity.class);
            } else {
                // Check if user is already logged in
                if (SupabaseManager.getCurrentUserId() != null) {
                    intent = new Intent(SplashActivity.this, MainActivity.class);
                } else {
                    intent = new Intent(SplashActivity.this, LoginActivity.class);
                }
            }
            
            startActivity(intent);
            finish();
        }).start();
    }
}