package com.example.maytinh;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private TextView tvExpression, tvResult;

    private String currentInput = "";
    private double firstNumber = 0;
    private String operator = "";
    private boolean isNewInput = true;
    private boolean hasOperator = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupNumberButtons();
        setupOperatorButtons();
        setupFunctionButtons();
    }

    private void initViews() {
        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);
    }

    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : numberButtonIds) {
            TextView button = findViewById(id);

            button.setOnClickListener(v -> {
                String number = ((TextView) v).getText().toString();
                inputNumber(number);
            });
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> inputDot());
    }

    private void setupOperatorButtons() {
        findViewById(R.id.btnPlus).setOnClickListener(v -> chooseOperator("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> chooseOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> chooseOperator("×"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> chooseOperator("÷"));
        findViewById(R.id.btnEqual).setOnClickListener(v -> calculateResult());
    }

    private void setupFunctionButtons() {
        findViewById(R.id.btnClear).setOnClickListener(v -> clearAll());
        findViewById(R.id.btnDelete).setOnClickListener(v -> deleteLastCharacter());
        findViewById(R.id.btnPercent).setOnClickListener(v -> calculatePercent());
    }

    private void inputNumber(String number) {
        if (isNewInput) {
            currentInput = "";
            isNewInput = false;
        }

        if (currentInput.equals("0")) {
            currentInput = number;
        } else {
            currentInput += number;
        }

        updateResultDisplay();
    }

    private void inputDot() {
        if (isNewInput) {
            currentInput = "0";
            isNewInput = false;
        }

        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) {
                currentInput = "0.";
            } else {
                currentInput += ".";
            }
        }

        updateResultDisplay();
    }

    private void chooseOperator(String selectedOperator) {
        if (currentInput.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số trước", Toast.LENGTH_SHORT).show();
            return;
        }

        firstNumber = Double.parseDouble(currentInput);
        operator = selectedOperator;
        hasOperator = true;
        isNewInput = true;

        tvExpression.setText(formatNumber(firstNumber) + " " + operator);
    }

    private void calculateResult() {
        if (!hasOperator || currentInput.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ phép tính", Toast.LENGTH_SHORT).show();
            return;
        }

        double secondNumber = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;

            case "-":
                result = firstNumber - secondNumber;
                break;

            case "×":
                result = firstNumber * secondNumber;
                break;

            case "÷":
                if (secondNumber == 0) {
                    tvResult.setText("Lỗi");
                    tvExpression.setText("Không thể chia cho 0");
                    resetCalculationState();
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        tvExpression.setText(
                formatNumber(firstNumber) + " " + operator + " " + formatNumber(secondNumber) + " ="
        );

        currentInput = formatNumber(result);
        tvResult.setText(currentInput);

        hasOperator = false;
        isNewInput = true;
    }

    private void calculatePercent() {
        if (currentInput.isEmpty()) {
            return;
        }

        double number = Double.parseDouble(currentInput);
        number = number / 100;

        currentInput = formatNumber(number);
        updateResultDisplay();
    }

    private void deleteLastCharacter() {
        if (currentInput.isEmpty() || isNewInput) {
            return;
        }

        currentInput = currentInput.substring(0, currentInput.length() - 1);

        if (currentInput.isEmpty()) {
            tvResult.setText("0");
        } else {
            updateResultDisplay();
        }
    }

    private void clearAll() {
        currentInput = "";
        firstNumber = 0;
        operator = "";
        hasOperator = false;
        isNewInput = true;

        tvExpression.setText("");
        tvResult.setText("0");
    }

    private void resetCalculationState() {
        currentInput = "";
        firstNumber = 0;
        operator = "";
        hasOperator = false;
        isNewInput = true;
    }

    private void updateResultDisplay() {
        tvResult.setText(currentInput);
    }

    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        } else {
            return String.valueOf(number);
        }
    }
}