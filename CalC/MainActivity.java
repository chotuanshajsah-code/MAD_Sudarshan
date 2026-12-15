
package com.example.calc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText input;

    Button btn0, btn1, btn2, btn3, btn4;
    Button btn5, btn6, btn7, btn8, btn9;

    Button add, min, mul, div, equal, clear;

    int num1 = 0, num2 = 0;
    char op = ' ';

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        input = findViewById(R.id.input);

        // Number buttons
        btn0 = findViewById(R.id.zero);
        btn1 = findViewById(R.id.one);
        btn2 = findViewById(R.id.two);
        btn3 = findViewById(R.id.three);
        btn4 = findViewById(R.id.four);
        btn5 = findViewById(R.id.five);
        btn6 = findViewById(R.id.six);
        btn7 = findViewById(R.id.seven);
        btn8 = findViewById(R.id.eight);
        btn9 = findViewById(R.id.nine);

        // Operator buttons
        add = findViewById(R.id.add);
        min = findViewById(R.id.min);
        mul = findViewById(R.id.mul);
        div = findViewById(R.id.div);

        equal = findViewById(R.id.equal);
        clear = findViewById(R.id.cc);

        // Number click listeners
        btn0.setOnClickListener(v -> number(0));
        btn1.setOnClickListener(v -> number(1));
        btn2.setOnClickListener(v -> number(2));
        btn3.setOnClickListener(v -> number(3));
        btn4.setOnClickListener(v -> number(4));
        btn5.setOnClickListener(v -> number(5));
        btn6.setOnClickListener(v -> number(6));
        btn7.setOnClickListener(v -> number(7));
        btn8.setOnClickListener(v -> number(8));
        btn9.setOnClickListener(v -> number(9));

        // Operator click listeners
        add.setOnClickListener(v -> operation('+'));
        min.setOnClickListener(v -> operation('-'));
        mul.setOnClickListener(v -> operation('*'));
        div.setOnClickListener(v -> operation('/'));

        // Equal button
        equal.setOnClickListener(v -> calculate());

        // Clear button
        clear.setOnClickListener(v -> {
            input.setText("");
            num1 = 0;
            num2 = 0;
            op = ' ';
        });
    }

    // Display numbers
    void number(int n) {
        String s = input.getText().toString();

        if (s.equals("Enter Number")) {
            s = "";
        }

        input.setText(s + n);
    }

    // Store first number and operator
    void operation(char operator) {
        String s = input.getText().toString();

        if (s.isEmpty()) {
            return;
        }

        num1 = Integer.parseInt(s);
        op = operator;

        input.setText("");
    }

    // Perform calculation
    void calculate() {
        String s = input.getText().toString();

        if (s.isEmpty() || op == ' ') {
            return;
        }

        num2 = Integer.parseInt(s);

        switch (op) {

            case '+':
                num1 = num1 + num2;
                break;

            case '-':
                num1 = num1 - num2;
                break;

            case '*':
                num1 = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    input.setText("Cannot divide by 0");
                    op = ' ';
                    return;
                }
                num1 = num1 / num2;
                break;
        }

        input.setText(String.valueOf(num1));
        op = ' ';
    }
}
