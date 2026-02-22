package com.example.shielamaedechavez02;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
        Button add, sub, mul, div;
        EditText fnum, snum;
        TextView result;

        add = findViewById(R.id.btnadd);
        sub = findViewById(R.id.btnsub);
        mul = findViewById(R.id.btnmul);
        div = findViewById(R.id.btndiv);

        fnum = findViewById(R.id.edtfnum);
        snum = findViewById(R.id.edtsnum);

        result = findViewById(R.id.txtResult);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(fnum.getText().toString().isEmpty()){

                    Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                    fnum.setText("0");

                } else if (snum.getText().toString().isEmpty()){
                    Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                    snum.setText("0");
                }else{
                    Double total;
                    total = Double.parseDouble(String.valueOf(fnum.getText())) + Double.parseDouble(String.valueOf(snum.getText()));
                    result.setText(" " + total.toString());
                }

                sub.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (fnum.getText().toString().isEmpty()) {
                            Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                            fnum.setText("0");
                        } else if (snum.getText().toString().isEmpty()) {
                            Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                            snum.setText("0");
                        } else {
                            Double total = Double.parseDouble(fnum.getText().toString())
                                    - Double.parseDouble(snum.getText().toString());
                            result.setText(" " + total);
                        }



                        mul.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (fnum.getText().toString().isEmpty()) {
                                    Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                                    fnum.setText("0");
                                } else if (snum.getText().toString().isEmpty()) {
                                    Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                                    snum.setText("0");
                                } else {
                                    Double total = Double.parseDouble(fnum.getText().toString())
                                            * Double.parseDouble(snum.getText().toString());
                                    result.setText("" + total);
                                }

                                div.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        if (fnum.getText().toString().isEmpty()) {
                                            Toast.makeText(MainActivity.this, "First Number is Empty", Toast.LENGTH_SHORT).show();
                                            fnum.setText("0");
                                        } else if (snum.getText().toString().isEmpty()) {
                                            Toast.makeText(MainActivity.this, "Second Number is Empty", Toast.LENGTH_SHORT).show();
                                            snum.setText("0");
                                        } else if (Double.parseDouble(snum.getText().toString()) == 0) {
                                            Toast.makeText(MainActivity.this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                                        } else {
                                            Double total = Double.parseDouble(fnum.getText().toString())
                                                    / Double.parseDouble(snum.getText().toString());
                                            result.setText(" " + total);
                                        }
                                    }
                                });
                            }
                        });
                    }
                });




            }
        });
    }
}