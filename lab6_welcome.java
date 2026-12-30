package com.example.ex;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class lab6_welcome extends AppCompatActivity {

    TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab6_welcome);

        txtWelcome = findViewById(R.id.txtWelcome);

        String username = getIntent().getStringExtra("username");

        txtWelcome.setText("Welcome, " + username);
    }
}
