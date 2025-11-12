package com.example.findme;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etEmail, etPassword, etPasswordConfirm;
    private Button btnRegister;

    private UserStore userStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        userStore = new UserStore(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etPasswordConfirm = findViewById(R.id.etPasswordConfirm);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> doRegister());
    }

    private void doRegister() {
        String email = etEmail.getText().toString().trim();
        String pw = etPassword.getText().toString().trim();
        String pw2 = etPasswordConfirm.getText().toString().trim();

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(pw) || TextUtils.isEmpty(pw2)) {
            Toast.makeText(this, "모든 항목을 입력해주세요.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!pw.equals(pw2)) {
            Toast.makeText(this, "비밀번호가 일치하지 않습니다.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (pw.length() < 6) {
            Toast.makeText(this, "비밀번호는 6자 이상이어야 합니다.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (userStore.userExists(email)) {
            Toast.makeText(this, "이미 존재하는 이메일입니다.", Toast.LENGTH_SHORT).show();
            return;
        }

        String hash = PasswordUtils.sha256(pw);
        boolean ok = userStore.saveUser(email, hash);

        if (ok) {
            Toast.makeText(this, "회원가입 성공! 이제 로그인하세요.", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "회원가입 저장 실패", Toast.LENGTH_SHORT).show();
        }
    }
}
