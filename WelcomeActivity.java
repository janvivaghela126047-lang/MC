package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class WelcomeActivity extends Activity {

    TextView displayUsername, displayPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        displayUsername = findViewById(R.id.displayUsername);
        displayPassword = findViewById(R.id.displayPassword);

        // Get username and password from previous screen
        String user = getIntent().getStringExtra("USERNAME");
        String pass = getIntent().getStringExtra("PASSWORD");

        // Display username and password
        displayUsername.setText("Username: " + user);
        displayPassword.setText("Password: " + pass);
    }
}
