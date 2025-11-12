package com.example.findme;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvGotoRegister;

    private UserStore userStore;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        userStore = new UserStore(this);
        session = new SessionManager(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGotoRegister = findViewById(R.id.tvGotoRegister);

        btnLogin.setOnClickListener(v -> doLogin());
        tvGotoRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void doLogin() {
        String email = etEmail.getText().toString().trim();
        String pw = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(pw)) {
            Toast.makeText(this, "이메일과 비밀번호를 입력하세요.", Toast.LENGTH_SHORT).show();
            return;
        }

        String savedHash = userStore.getPasswordHash(email);
        if (savedHash == null) {
            Toast.makeText(this, "존재하지 않는 계정입니다.", Toast.LENGTH_SHORT).show();
            return;
        }

        String inputHash = PasswordUtils.sha256(pw);
        if (!inputHash.equals(savedHash)) {
            Toast.makeText(this, "비밀번호가 올바르지 않습니다.", Toast.LENGTH_SHORT).show();
            return;
        }

        // 로그인 성공 → 세션 저장 → 메인 이동
        session.setLoggedInEmail(email);
        Toast.makeText(this, "로그인 성공", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, MainActivity.class));
        finishAffinity();
    }
}