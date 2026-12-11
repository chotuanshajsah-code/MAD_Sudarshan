package com.example.linearlayout;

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

    EditText First;
    Button Equalb,Cb,Nineb,Addb,Sixb,Sevb,Eigb,Subb,Fivb,Fourb,Thrb,Mulb,Zerb,Oneb,Twob,Divb;
    TextView Result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        First=findViewById(R.id.input);

         Addb=findViewById(R.id.add);
         Equalb=findViewById(R.id.equal);
         Cb=findViewById(R.id.cc);
         Nineb=findViewById(R.id.nine);
         Sixb=findViewById(R.id.six);
         Sevb=findViewById(R.id.seven);
         Eigb=findViewById(R.id.eight);
         Fivb=findViewById(R.id.five);
         Fourb=findViewById(R.id.four);
         Thrb=findViewById(R.id.three);
         Zerb=findViewById(R.id.zero);
         Oneb=findViewById(R.id.one);
         Twob=findViewById(R.id.two);
         Subb=findViewById(R.id.min);
         Mulb=findViewById(R.id.mul);
         Divb=findViewById(R.id.div);
         Result=findViewById(R.id.input);

       Addb.setOnClickListener(view -> {
           int num1=Integer.parseInt(First.getText().toString());
           int num2=Integer.parseInt(First.getText().toString());

           Result.setText(String.valueOf(num1+num2));
       });

       Subb.setOnClickListener(view -> {
           int num1=Integer.parseInt(First.getText().toString());
           int num2=Integer.parseInt(First.getText().toString());

           Result.setText(String.valueOf(num1-num2));
       });

        Mulb.setOnClickListener(view -> {
            int num1=Integer.parseInt(First.getText().toString());
            int num2=Integer.parseInt(First.getText().toString());

            Result.setText(String.valueOf(num1*num2));
        });

        Divb.setOnClickListener(view -> {
            int num1=Integer.parseInt(First.getText().toString());
            int num2=Integer.parseInt(First.getText().toString());

            if(num2==0){
                Result.setText("Second Number Cannot be Zero !!");
            }
            else {
                Result.setText(String.valueOf(num1 / num2));
            }
        });
    }
}