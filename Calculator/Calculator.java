package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText Numone, Numtwo;

    private Button SubButton, AddButton, MulButton,
            DivButton, HisButton, ClrButton;

    private TextView output, History;

    boolean isHis = true;

    String current;

    List<String> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Numone = findViewById(R.id.num1);
        Numtwo = findViewById(R.id.num2);

        SubButton = findViewById(R.id.subButton);
        AddButton = findViewById(R.id.addButton);
        MulButton = findViewById(R.id.mulButton);
        DivButton = findViewById(R.id.divButton);
        HisButton = findViewById(R.id.hisButton);
        ClrButton = findViewById(R.id.clrButton);

        output = findViewById(R.id.output);
        History = findViewById(R.id.history);


        AddButton.setOnClickListener(v -> {
                int number1 = Integer.parseInt(Numone.getText().toString());
                int number2 = Integer.parseInt(Numtwo.getText().toString());
                int result = number1 + number2;
                output.setText(String.valueOf(result));
                current = number1 + "+" + number2 + "=" + result;
                list.add(current);
        });


        SubButton.setOnClickListener(v -> {
                int number1 = Integer.parseInt(Numone.getText().toString());
                int number2 = Integer.parseInt(Numtwo.getText().toString());
                int result = number1 - number2;
                output.setText(String.valueOf(result));
                current = number1 + "-" + number2 + "=" + result;
                list.add(current);

        });

        MulButton.setOnClickListener(v -> {
                int number1 = Integer.parseInt(Numone.getText().toString());
                int number2 = Integer.parseInt(Numtwo.getText().toString());
                int result = number1 * number2;
                output.setText(String.valueOf(result));

                current = number1 + "*" + number2 + "=" + result;
                list.add(current);

        });

        DivButton.setOnClickListener(v -> {
                double number1 = Double.parseDouble(Numone.getText().toString());
                double number2 = Double.parseDouble(Numtwo.getText().toString());

                if (number2 != 0) {
                    double result = number1 / number2;

                    output.setText(String.valueOf(result));

                    current = number1 + "/" + number2 + "=" + result;
                    list.add(current);

                } else {
                    output.setText("2nd number should not be 0");
                }
        });

        HisButton.setOnClickListener(v -> {
            if (isHis) {
                HisButton.setText("Close history");
                if (!list.isEmpty()) {
                    History.setText("");
                    for (String item : list) {
                        History.append(item + "\n");
                    }

                } else {
                    History.setText("Nothing in history 🤷‍♂️");
                }

                isHis = false;

            } else {

                HisButton.setText("Show history");
                History.setText("");

                isHis = true;
            }
        });

        ClrButton.setOnClickListener(v -> {
            list.clear();
            History.setText("");
            output.setText("");

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}