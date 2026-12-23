
package com.example.janvi_105;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class lab_19 extends AppCompatActivity {

    EditText editURL;
    Button btnDisplay;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.lab_19);

        editURL = findViewById(R.id.editURL);
        btnDisplay = findViewById(R.id.btnDisplay);
        txtResult = findViewById(R.id.txtResult);

        btnDisplay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String url = editURL.getText().toString();

                if (url.isEmpty()) {
                    txtResult.setText("Please enter a URL");
                } else {
                    txtResult.setText("Entered URL: " + url);
                }
            }
        });
    }
}
