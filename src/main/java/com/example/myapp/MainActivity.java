package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView display;
    private Button addButton, subtractButton, multiplyButton, divideButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);
        addButton = findViewById(R.id.add_button);
        subtractButton = findViewById(R.id.subtract_button);
        multiplyButton = findViewById(R.id.multiply_button);
        divideButton = findViewById(R.id.divide_button);

        addButton.setOnClickListener(v -> calculate(display, 1, 2, "+"));
        subtractButton.setOnClickListener(v -> calculate(display, 1, 2, "-"));
        multiplyButton.setOnClickListener(v -> calculate(display, 1, 2, "*"));
        divideButton.setOnClickListener(v -> calculate(display, 1, 2, "/"));
    }

    private int calculate(TextView display, int a, int b, String operator) {
        int result;
        switch (operator) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                result = a / b;
                break;
            default:
                result = 0;
                break;
        }
        display.setText(String.valueOf(result));
        return result;
    }
}
