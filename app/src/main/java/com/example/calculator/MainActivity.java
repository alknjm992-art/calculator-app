package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.app.Activity;

public class MainActivity extends Activity {

 private TextView tvResult;
 private StringBuilder currentInput = new StringBuilder();
 private double firstOperand = 0;
 private String operator = "";
 private boolean startNewInput = true;

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);
 setContentView(R.layout.activity_main);

 tvResult = findViewById(R.id.tvResult);

 setClickListener(R.id.btn0, "0");
 setClickListener(R.id.btn1, "1");
 setClickListener(R.id.btn2, "2");
 setClickListener(R.id.btn3, "3");
 setClickListener(R.id.btn4, "4");
 setClickListener(R.id.btn5, "5");
 setClickListener(R.id.btn6, "6");
 setClickListener(R.id.btn7, "7");
 setClickListener(R.id.btn8, "8");
 setClickListener(R.id.btn9, "9");
 setClickListener(R.id.btnDot, ".");

 findViewById(R.id.btnAdd).setOnClickListener(v -> handleOperator("+"));
 findViewById(R.id.btnSub).setOnClickListener(v -> handleOperator("-"));
 findViewById(R.id.btnMul).setOnClickListener(v -> handleOperator("*"));
 findViewById(R.id.btnDiv).setOnClickListener(v -> handleOperator("/"));

 findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());
 findViewById(R.id.btnClear).setOnClickListener(v -> clear());
 findViewById(R.id.btnBack).setOnClickListener(v -> backspace());
 }

 private void setClickListener(int id, String value) {
 findViewById(id).setOnClickListener(v -> {
 if (startNewInput && !operator.isEmpty()) {
 currentInput.setLength(0);
 startNewInput = false;
 }
 currentInput.append(value);
 tvResult.setText(currentInput.toString());
 });
 }

 private void handleOperator(String op) {
 if (currentInput.length() == 0) return;
 firstOperand = Double.parseDouble(currentInput.toString());
 operator = op;
 startNewInput = true;
 }

 private void calculate() {
 if (operator.isEmpty() || currentInput.length() == 0) return;
 double secondOperand = Double.parseDouble(currentInput.toString());
 double result = 0;

 switch (operator) {
 case "+": result = firstOperand + secondOperand; break;
 case "-": result = firstOperand - secondOperand; break;
 case "*": result = firstOperand * secondOperand; break;
 case "/": result = firstOperand / secondOperand; break;
 }

 currentInput.setLength(0);
 currentInput.append(result);
 tvResult.setText(currentInput.toString());
 operator = "";
 startNewInput = true;
 }

 private void clear() {
 currentInput.setLength(0);
 firstOperand = 0;
 operator = "";
 startNewInput = true;
 tvResult.setText("0");
 }

 private void backspace() {
 if (currentInput.length() > 0) {
 currentInput.deleteCharAt(currentInput.length() - 1);
 tvResult.setText(currentInput.length() == 0 ? "0" : currentInput.toString());
 }
 }
}
