package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {

    EditText username, password;
    Button loginButton;

    // Correct login details
    String correctUsername = "admin";
    String correctPassword = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String user = username.getText().toString().trim();
                String pass = password.getText().toString();

                if (user.equals(correctUsername) &&
                        pass.equals(correctPassword)) {

                    Toast.makeText(MainActivity.this,
                            "Login Successful!",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(
                            MainActivity.this,
                            WelcomeActivity.class
                    );

                    intent.putExtra("USERNAME", user);
                    intent.putExtra("PASSWORD", pass);

                    startActivity(intent);

                } else {

                    Toast.makeText(MainActivity.this,
                            "Invalid Username or Password!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
