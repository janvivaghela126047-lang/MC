package com.example.ex;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class lab7_2 extends AppCompatActivity {

    TextView txtUsername, txtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab7_2);

        txtUsername = findViewById(R.id.txtUsername);
        txtPassword = findViewById(R.id.txtPassword);

        String username = getIntent().getStringExtra("username");
        String password = getIntent().getStringExtra("password");

        txtUsername.setText("Username: " + username);
        txtPassword.setText("Password: " + password);
    }
}
