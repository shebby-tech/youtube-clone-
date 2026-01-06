package com.example.hospitalmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Set a delay for the splash screen (3 seconds)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Transition to the next activity (e.g., MainActivity)
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Close the SplashActivity
            }
        }, 3000); // 3 seconds delay
    }
}
