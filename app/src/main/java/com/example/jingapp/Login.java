package com.example.jingapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class Login extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private ConstraintLayout btnLoginLayout, btnGoogleLayout, btnFacebookLayout, btnCreateAccountLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);

        btnLoginLayout = findViewById(R.id.btnLogInLayout);
        btnGoogleLayout = findViewById(R.id.btnGoogleLayout);
        btnFacebookLayout = findViewById(R.id.btnFacebookLayout);
        btnCreateAccountLayout = findViewById(R.id.btnCreateAccountLayout);

        btnLoginLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)) {
                    Toast.makeText(Login.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Login.this, "Login Successful", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnGoogleLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Login.this, "Google login clicked", Toast.LENGTH_SHORT).show();
            }
        });

        btnFacebookLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Login.this, "Facebook login clicked", Toast.LENGTH_SHORT).show();
            }
        });

        btnCreateAccountLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(Login.this, "Create Account clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
