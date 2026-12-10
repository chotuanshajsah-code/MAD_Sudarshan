package com.example.firstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText UserName, PassWord;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button myButton = findViewById(R.id.button1);
        UserName=findViewById(R.id.userName);
        PassWord=findViewById(R.id.passWord);

        myButton.setOnClickListener(v->{
            String user=UserName.getText().toString();
            String pass=PassWord.getText().toString();

            if(user.equals("user") && pass.equals("Passw#7894")){
                Intent intent=new Intent(MainActivity.this,SuccessActivity.class);
                startActivity(intent);
            }else{
                Toast.makeText(MainActivity.this,"Invalid Username and Password",Toast.LENGTH_SHORT).show();
            }
        });
    }

}