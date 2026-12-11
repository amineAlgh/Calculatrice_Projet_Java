package com.example.myfirstapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity3 extends MainActivity2 {

    Button btnSin, btnCos, btnTan, btnLn, btnExp;

    @Override
    protected int getCalculatorLayout() {
        return R.layout.activity_main3;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        btnSin = findViewById(R.id.btnSin);
        btnCos = findViewById(R.id.btnCos);
        btnTan = findViewById(R.id.btnTan);
        btnLn = findViewById(R.id.btnLn);
        btnExp = findViewById(R.id.btnExp);

        btnSin.setOnClickListener(this);
        btnCos.setOnClickListener(this);
        btnTan.setOnClickListener(this);
        btnLn.setOnClickListener(this);
        btnExp.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnSin) {
            if (secondNumber == false) {
                if (temp1.isEmpty()) {
                    return;
                }
                double temp4 = Math.sin(Double.parseDouble(temp1) * Math.PI / 180);
                temp1 = String.valueOf(temp4);
                affichage.setText(temp1);
            } else {
                if (temp2.isEmpty()) {
                    return;
                }

                double temp4 = Math.sin(Double.parseDouble(temp2) * Math.PI / 180);
                temp2 = String.valueOf(temp4);
                affichage.setText(temp2);
            }
        }

        if (id == R.id.btnCos) {
            if (secondNumber == false) {
                if (temp1.isEmpty()) {
                    return;
                }
                double temp4 = Math.cos(Double.parseDouble(temp1) * Math.PI / 180);
                temp1 = String.valueOf(temp4);
                affichage.setText(temp1);
            } else {
                if (temp2.isEmpty()) {
                    return;
                }

                double temp4 = Math.cos(Double.parseDouble(temp2) * Math.PI / 180);
                temp2 = String.valueOf(temp4);
                affichage.setText(temp2);
            }
        }

        if (id == R.id.btnTan) {
            if (secondNumber == false) {
                if (temp1.isEmpty()) {
                    return;
                }
                double x = Double.parseDouble(temp1);
                if (x % 180 == 90 || x % 180 == -90) {
                    return;
                }

                double temp4 = Math.tan(x * Math.PI / 180);

                temp1 = String.valueOf(temp4);
                affichage.setText(temp1);

            } else {
                if (temp2.isEmpty()) {
                    return;
                }
                double x = Double.parseDouble(temp2);
                if (x % 180 == 90 || x % 180 == -90) {
                    return;
                }
                double temp4 = Math.tan(x * Math.PI / 180);
                temp2 = String.valueOf(temp4);
                affichage.setText(temp2);
            }
        }
        if (id == R.id.btnLn) {
            if (secondNumber == false) {
                if (temp1.isEmpty()) {
                    return;
                }
                if (Double.parseDouble(temp1) <= 0) {
                    return;
                }

                double temp4 = Math.log(Double.parseDouble(temp1));
                temp1 = String.valueOf(temp4);
                affichage.setText(temp1);

            } else {
                if (temp2.isEmpty()) {
                    return;
                }
                if (Double.parseDouble(temp2) <= 0) {
                    return;
                }
                double temp4 = Math.log(Double.parseDouble(temp2));
                temp2 = String.valueOf(temp4);
                affichage.setText(temp2);
            }
        }

        if (id == R.id.btnExp) {
            if (secondNumber == false) {
                if (temp1.isEmpty()) {
                    return;
                }
                double x = Double.parseDouble(temp1);
                double temp4 = Math.exp(x);
                temp1 = String.valueOf(temp4);
                affichage.setText(temp1);

            } else {
                if (temp2.isEmpty()) {
                    return;
                }

                double x = Double.parseDouble(temp2);
                double temp4 = Math.exp(x);
                temp2 = String.valueOf(temp4);
                affichage.setText(temp2);
            }
        }
        super.onClick(v);
    }
}