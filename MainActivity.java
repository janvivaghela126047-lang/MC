package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView result;

    Button add, subtract, multiply, divide, mod, clear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result = findViewById(R.id.result);

        add = findViewById(R.id.add);
        subtract = findViewById(R.id.subtract);
        multiply = findViewById(R.id.multiply);
        divide = findViewById(R.id.divide);
        mod = findViewById(R.id.mod);
        clear = findViewById(R.id.clear);

        add.setOnClickListener(v -> calculate("+"));
        subtract.setOnClickListener(v -> calculate("-"));
        multiply.setOnClickListener(v -> calculate("*"));
        divide.setOnClickListener(v -> calculate("/"));
        mod.setOnClickListener(v -> calculate("%"));

        clear.setOnClickListener(v -> {
            num1.setText("");
            num2.setText("");
            result.setText("Result: 0");
        });
    }

    private void calculate(String operator) {

        String a = num1.getText().toString().trim();
        String b = num2.getText().toString().trim();

        if (a.isEmpty() || b.isEmpty()) {
            Toast.makeText(this,
                    "Please enter both numbers",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        double n1, n2, answer;

        try {
            n1 = Double.parseDouble(a);
            n2 = Double.parseDouble(b);

            switch (operator) {

                case "+":
                    answer = n1 + n2;
                    break;

                case "-":
                    answer = n1 - n2;
                    break;

                case "*":
                    answer = n1 * n2;
                    break;

                case "/":
                    if (n2 == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }
                    answer = n1 / n2;
                    break;

                case "%":
                    if (n2 == 0) {
                        result.setText("Cannot divide by zero");
                        return;
                    }
                    answer = n1 % n2;
                    break;

                default:
                    return;
            }

            result.setText("Result: " + answer);

        } catch (NumberFormatException e) {
            Toast.makeText(this,
                    "Invalid number",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
