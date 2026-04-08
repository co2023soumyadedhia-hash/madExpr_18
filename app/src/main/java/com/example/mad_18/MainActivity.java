package com.example.mad_18;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    EditText etCelsius;
    Button btnConvert;
    TextView tvResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);        setContentView(R.layout.activity_main);
        etCelsius = findViewById(R.id.etCelsius);
        btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (etCelsius.getText().toString().isEmpty()) {                   Toast.makeText(MainActivity.this, "Enter value", Toast.LENGTH_SHORT).show();
                    return;
                }
                double celsius = Double.parseDouble(etCelsius.getText().toString());
                // Formula
                double fahrenheit = (celsius * 9/5) + 32;
                tvResult.setText("Fahrenheit: " + fahrenheit);
            }
        });
    }   }