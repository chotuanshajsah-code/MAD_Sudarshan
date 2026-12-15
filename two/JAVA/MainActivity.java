
package com.example.firstapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText First, Second;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        Button myButton = findViewById(R.id.button1);

        First = findViewById(R.id.userName);
        Second = findViewById(R.id.passWord);
        resultText = findViewById(R.id.resultText);

        myButton.setOnClickListener(v -> {

            String first = First.getText().toString();
            String second = Second.getText().toString();

            if (first.equals(second)) {

                resultText.setText("Both are SAME");
                resultText.setTextColor(getResources().getColor(android.R.color.holo_green_dark));

            } else {

                resultText.setText("Both are DIFFERENT");
                resultText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));

            }
        });
    }
}
