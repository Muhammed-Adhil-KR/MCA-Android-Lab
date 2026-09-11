package com.example.calculator_gridlayout;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView display;

    double firstNumber = 0;
    double secondNumber = 0;

    String operator = "";

    boolean newNumber = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        display = findViewById(R.id.display);

        Button btn0 = findViewById(R.id.btn0);
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSub = findViewById(R.id.btnSub);
        Button btnMul = findViewById(R.id.btnMul);
        Button btnDiv = findViewById(R.id.btnDiv);

        Button btnEqual = findViewById(R.id.btnEqual);
        Button btnC = findViewById(R.id.btnC);

        btn0.setOnClickListener(v -> addNumber("0"));
        btn1.setOnClickListener(v -> addNumber("1"));
        btn2.setOnClickListener(v -> addNumber("2"));
        btn3.setOnClickListener(v -> addNumber("3"));
        btn4.setOnClickListener(v -> addNumber("4"));
        btn5.setOnClickListener(v -> addNumber("5"));
        btn6.setOnClickListener(v -> addNumber("6"));
        btn7.setOnClickListener(v -> addNumber("7"));
        btn8.setOnClickListener(v -> addNumber("8"));
        btn9.setOnClickListener(v -> addNumber("9"));

        btnAdd.setOnClickListener(v -> selectOperator("+"));
        btnSub.setOnClickListener(v -> selectOperator("-"));
        btnMul.setOnClickListener(v -> selectOperator("*"));
        btnDiv.setOnClickListener(v -> selectOperator("/"));

        btnEqual.setOnClickListener(v -> calculate());

        btnC.setOnClickListener(v -> clearCalculator());
    }

    private void addNumber(String number) {

        if (newNumber || display.getText().toString().equals("0")) {
            display.setText(number);
            newNumber = false;
        } else {
            display.append(number);
        }
    }

    private void selectOperator(String op) {

        try {
            firstNumber = Double.parseDouble(
                    display.getText().toString()
            );

            operator = op;

            newNumber = true;

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Invalid number",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void calculate() {

        if (operator.isEmpty()) {
            return;
        }

        try {

            secondNumber = Double.parseDouble(
                    display.getText().toString()
            );

            double result = 0;

            switch (operator) {

                case "+":
                    result = firstNumber + secondNumber;
                    break;

                case "-":
                    result = firstNumber - secondNumber;
                    break;

                case "*":
                    result = firstNumber * secondNumber;
                    break;

                case "/":

                    if (secondNumber == 0) {

                        Toast.makeText(
                                this,
                                "Cannot divide by zero",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    result = firstNumber / secondNumber;
                    break;
            }

            if (result == (long) result) {

                display.setText(
                        String.valueOf((long) result)
                );

            } else {

                display.setText(
                        String.valueOf(result)
                );
            }

            firstNumber = result;

            operator = "";

            newNumber = true;

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Error",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void clearCalculator() {

        firstNumber = 0;
        secondNumber = 0;

        operator = "";

        display.setText("0");

        newNumber = true;
    }
}