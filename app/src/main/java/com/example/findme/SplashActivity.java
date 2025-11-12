package com.example.findme;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SessionManager sm = new SessionManager(this);

            Intent intent;
            if (sm.getLoggedInEmail() != null) {
                intent = new Intent(this, MainActivity.class);
            } else {
                intent = new Intent(this, AuthActivity.class);
            }

            startActivity(intent);

            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);

            finish();
        }, 3000); // 3초 대기
    }
}

