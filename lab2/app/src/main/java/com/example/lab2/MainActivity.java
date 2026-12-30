
package com.example.lab2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b0;
    Button bdot,bcl,bplus,bminus,bmulti,bdiv,beql;

    EditText ET_Result;

    Float v1, v2;
    Boolean add = false, sub = false;
    Boolean multi = false, div = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);
        b3 = findViewById(R.id.b3);
        b4 = findViewById(R.id.b4);
        b5 = findViewById(R.id.b5);
        b6 = findViewById(R.id.b6);
        b7 = findViewById(R.id.b7);
        b8 = findViewById(R.id.b8);
        b9 = findViewById(R.id.b9);
        b0 = findViewById(R.id.b0);

        bdot = findViewById(R.id.bdot);
        bcl = findViewById(R.id.bcl);

        bplus = findViewById(R.id.bplus);
        bminus = findViewById(R.id.bminus);
        bmulti = findViewById(R.id.bmulti);
        bdiv = findViewById(R.id.bdiv);
        beql = findViewById(R.id.beql);

        ET_Result = findViewById(R.id.ET_Result);

        // Number buttons
        b1.setOnClickListener(v -> ET_Result.append("1"));
        b2.setOnClickListener(v -> ET_Result.append("2"));
        b3.setOnClickListener(v -> ET_Result.append("3"));
        b4.setOnClickListener(v -> ET_Result.append("4"));
        b5.setOnClickListener(v -> ET_Result.append("5"));
        b6.setOnClickListener(v -> ET_Result.append("6"));
        b7.setOnClickListener(v -> ET_Result.append("7"));
        b8.setOnClickListener(v -> ET_Result.append("8"));
        b9.setOnClickListener(v -> ET_Result.append("9"));
        b0.setOnClickListener(v -> ET_Result.append("0"));

        // Decimal
        bdot.setOnClickListener(v -> {
            String s = ET_Result.getText().toString();

            int lastOperator = Math.max(
                    Math.max(s.lastIndexOf("+"), s.lastIndexOf("-")),
                    Math.max(s.lastIndexOf("*"), s.lastIndexOf("/"))
            );

            String lastNumber = s.substring(lastOperator + 1);

            if (!lastNumber.contains(".")) {
                ET_Result.append(".");
            }
        });

        // Addition
        bplus.setOnClickListener(v -> ET_Result.append("+"));

        // Subtraction
        bminus.setOnClickListener(v -> ET_Result.append("-"));

        // Multiplication
        bmulti.setOnClickListener(v -> ET_Result.append("*"));

        // Division
        bdiv.setOnClickListener(v -> ET_Result.append("/"));

        // Clear
        bcl.setOnClickListener(v -> {
            ET_Result.setText("");
        });

        // Equal
        beql.setOnClickListener(v -> {

            try {
                String expression = ET_Result.getText().toString();

                double result = calculate(expression);

                ET_Result.setText(String.valueOf(result));

            } catch (Exception e) {
                ET_Result.setText("Error");
            }
        });
    }

    // Calculate expression
    public double calculate(String expression) {

        java.util.ArrayList<Double> numbers =
                new java.util.ArrayList<>();

        java.util.ArrayList<Character> operators =
                new java.util.ArrayList<>();

        String[] parts = expression.split("[+\\-*/]");

        for (String part : parts) {
            numbers.add(Double.parseDouble(part));
        }

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            if (c == '+' || c == '-' || c == '*' || c == '/') {
                operators.add(c);
            }
        }

        // Multiplication and division first
        for (int i = 0; i < operators.size();) {

            char op = operators.get(i);

            if (op == '*' || op == '/') {

                double a = numbers.get(i);
                double b = numbers.get(i + 1);

                if (op == '/' && b == 0) {
                    throw new ArithmeticException();
                }

                double result = (op == '*') ? a * b : a / b;

                numbers.set(i, result);
                numbers.remove(i + 1);
                operators.remove(i);

            } else {
                i++;
            }
        }

        // Addition and subtraction
        double result = numbers.get(0);

        for (int i = 0; i < operators.size(); i++) {

            char op = operators.get(i);
            double next = numbers.get(i + 1);

            if (op == '+') {
                result += next;
            } else if (op == '-') {
                result -= next;
            }
        }

        return result;
    }
}
