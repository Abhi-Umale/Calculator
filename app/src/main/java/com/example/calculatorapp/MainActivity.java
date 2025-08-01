package com.example.calculatorapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView txt_Input, txt_Result;
    Button btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn0, btnDot,btnC, btnEquals,
            btnAdd, btnSub, btnMul, btnDiv, btnPer, btnBracket, btnAC;
    String data;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();

    }

    public void init(){

        txt_Input = findViewById(R.id.txt_input);
        txt_Result = findViewById(R.id.txt_result);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
        btn0 = findViewById(R.id.btn0);

        btnDot = findViewById(R.id.btnDot);
        btnC = findViewById(R.id.btnC);
        btnEquals = findViewById(R.id.btnEquals);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnPer = findViewById(R.id.btnPer);
        btnBracket = findViewById(R.id.btnBracket);
        btnAC = findViewById(R.id.btnAc);

        btn0.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"0");
            }
        });
        btn1.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"1");
            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"2");
            }
        });
        btn3.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"3");
            }
        });
        btn4.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"4");
            }
        });
        btn5.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"5");
            }
        });
        btn6.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"6");
            }
        });
        btn7.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"7");
            }
        });
        btn8.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"8");
            }
        });
        btn9.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")

            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"9");
            }
        });
        btnDot.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+".");
            }
        });
        btnC.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                if (!data.isEmpty()){
                    data = data.substring(0,data.length()-1);
                    txt_Input.setText(data);

                }
            }
        });
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"+");
            }
        });
        btnSub.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"-");
            }
        });
        btnMul.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"*");
            }
        });
        btnDiv.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"/");
            }
        });
        btnPer.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"%");
            }
        });
        btnBracket.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText(data+"()");
            }
        });
        btnAC.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();
                txt_Input.setText("");
                txt_Result.setText("");
            }
        });
        btnEquals.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View view) {
                data = txt_Input.getText().toString();

                try {
                    Expression expression = new ExpressionBuilder(data).build();
                     double result = expression.evaluate();
                    txt_Result.setText(String.valueOf(result));
                } catch (Exception e) {
                    txt_Input.setText("Error");
                }


            }
        });
    }

}