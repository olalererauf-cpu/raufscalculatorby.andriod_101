package com.example.raufsscientificcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView display;
    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean isOperatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        // Array of all button IDs to assign click listener dynamically
        int[] buttonIds = {
                R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
                R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9,
                R.id.btn_dot, R.id.btn_add, R.id.btn_sub, R.id.btn_mul, R.id.btn_div,
                R.id.btn_clear, R.id.btn_equal, R.id.btn_power, R.id.btn_sqrt,
                R.id.btn_sin, R.id.btn_cos, R.id.btn_tan, R.id.btn_pi
        };

        for (int id : buttonIds) {
            findViewById(id).setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {
        Button button = (Button) v;
        String buttonText = button.getText().toString();

        switch (buttonText) {
            case "C":
                currentInput = "";
                firstNumber = 0;
                operator = "";
                display.setText("0");
                break;

            case "+":
            case "-":
            case "×":
            case "÷":
            case "x^y":
                if (!currentInput.isEmpty()) {
                    firstNumber = Double.parseDouble(currentInput);
                    operator = buttonText;
                    isOperatorPressed = true;
                }
                break;

            case "=":
                if (!operator.isEmpty() && !currentInput.isEmpty()) {
                    double secondNumber = Double.parseDouble(currentInput);
                    double result = 0;

                    switch (operator) {
                        case "+": result = firstNumber + secondNumber; break;
                        case "-": result = firstNumber - secondNumber; break;
                        case "×": result = firstNumber * secondNumber; break;
                        case "÷":
                            if (secondNumber != 0) result = firstNumber / secondNumber;
                            else display.setText("Error");
                            break;
                        case "x^y": result = Math.pow(firstNumber, secondNumber); break;
                    }

                    display.setText(String.valueOf(result));
                    currentInput = String.valueOf(result);
                    operator = "";
                }
                break;

            case "√":
                if (!currentInput.isEmpty()) {
                    double num = Double.parseDouble(currentInput);
                    double result = Math.sqrt(num);
                    display.setText(String.valueOf(result));
                    currentInput = String.valueOf(result);
                }
                break;

            case "sin":
            case "cos":
            case "tan":
                if (!currentInput.isEmpty()) {
                    double degrees = Double.parseDouble(currentInput);
                    double radians = Math.toRadians(degrees);
                    double result = 0;

                    if (buttonText.equals("sin")) result = Math.sin(radians);
                    else if (buttonText.equals("cos")) result = Math.cos(radians);
                    else if (buttonText.equals("tan")) result = Math.tan(radians);

                    display.setText(String.valueOf(result));
                    currentInput = String.valueOf(result);
                }
                break;

            case "π":
                currentInput = String.valueOf(Math.PI);
                display.setText(currentInput);
                break;

            default: // Handles numbers and decimal point
                if (isOperatorPressed) {
                    currentInput = "";
                    isOperatorPressed = false;
                }
                if (currentInput.equals("0") && !buttonText.equals(".")) {
                    currentInput = buttonText;
                } else {
                    currentInput += buttonText;
                }
                display.setText(currentInput);
                break;
        }
    }
}