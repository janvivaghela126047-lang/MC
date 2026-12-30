package com.example.ex;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class lab_4 extends AppCompatActivity {

    EditText editText;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab_4);

        editText = findViewById(R.id.editText);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {

            String text = editText.getText().toString();

            Toast.makeText(
                    lab_4.this,
                    text,
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}
