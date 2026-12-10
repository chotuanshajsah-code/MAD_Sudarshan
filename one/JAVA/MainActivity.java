
package com.example.firstapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText userInput;
    Button myButton;
    TextView outputText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userInput = findViewById(R.id.userInput);
        myButton = findViewById(R.id.button1);
        outputText = findViewById(R.id.outputText);


        myButton.setOnClickListener(v -> {

            String input = userInput.getText().toString();

            outputText.setText(input);

        });
    }
}
