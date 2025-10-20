package com.example.assignment1f25;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;






public class MainActivity extends AppCompatActivity {
     EditText vHours, vRate, vTax;
    Button btnCalculate, btnAbout;
    TextView vResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        vHours = findViewById(R.id.vHours);
        vRate = findViewById(R.id.vRate);
        vTax = findViewById(R.id.vTax);
        vResult = findViewById(R.id.vResult);
    }

    public  void openAbout(View view){
          Intent intent = new Intent(this, AboutActivity.class);
          startActivity(intent);
      }

    public void calculatePay(View v) {
        double hours = Double.parseDouble(vHours.getText().toString());
        double rate = Double.parseDouble(vRate.getText().toString());
        double taxR = Double.parseDouble(vTax.getText().toString());

        double pay, overtimePay = 0, totalPay, tax;
        if (hours <= 40) {
            pay = hours * rate;
        } else {
            pay = 40 * rate;
            overtimePay = (hours - 40) * (rate * 1.5);
        }
        totalPay = pay + overtimePay;
        tax = pay * taxR;

        String result = "Pay: " + pay + "\nOvertime Pay: " + overtimePay + "\nTotal Pay: " + totalPay + "\nTax: " + tax;
        vResult.setText(result);
    }
}




















