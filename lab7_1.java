package com.example.ex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class lab7_1 extends AppCompatActivity {

    EditText edtUser, edtPass;
    Button btnVerify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab7_1);

        edtUser = findViewById(R.id.edtUser);
        edtPass = findViewById(R.id.edtPass);
        btnVerify = findViewById(R.id.btnVerify);

        btnVerify.setOnClickListener(v -> {

            String username = edtUser.getText().toString();
            String password = edtPass.getText().toString();

            if (username.equals("admin") &&
                    password.equals("1234")) {

                Intent intent = new Intent(
                        lab7_1.this,
                        lab7_2.class
                );

                intent.putExtra("username", username);
                intent.putExtra("password", password);

                startActivity(intent);

            } else {

                Toast.makeText(
                        lab7_1.this,
                        "Invalid Username or Password",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
