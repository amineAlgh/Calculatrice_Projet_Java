package com.example.myfirstapplication;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity implements View.OnClickListener {
    Button btn0,btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,btnPlus,btnMoins,btnMult,btnDiv,btnPoint,btnEgal,btnCE,btnModulo,btnC,btnErase,btnSigne,btn1x,btnX2,btnSqrt;
    TextView affichage;
    boolean secondNumber = false;
    String temp1 = "";
    String temp2 = "";
    int temp3 = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(getCalculatorLayout());
        setTitle(this instanceof MainActivity3 ? "Scientifique" : "Standard");
        affichage = findViewById(R.id.affichage);
        btn0 = findViewById(R.id.btn0);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);
        btn6 = findViewById(R.id.btn6);
        btn7 = findViewById(R.id.btn7);
        btn8 = findViewById(R.id.btn8);
        btn9 = findViewById(R.id.btn9);
        btnPlus = findViewById(R.id.btnPlus);
        btnMoins = findViewById(R.id.btnSub);
        btnMult = findViewById(R.id.btnMult);
        btnDiv = findViewById(R.id.btnDiv);
        btnPoint = findViewById(R.id.btnDot);
        btnEgal = findViewById(R.id.btnEgal);
        btnCE = findViewById(R.id.btnCE);
        btnModulo = findViewById(R.id.btnModulo);
        btnC = findViewById(R.id.btnC);
        btnErase = findViewById(R.id.btnErase);
        btnSigne = findViewById(R.id.btnSigne);
        btn1x = findViewById(R.id.btn1x);
        btnX2 = findViewById(R.id.btnX2);
        btnSqrt = findViewById(R.id.btnSqrt);
        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn3.setOnClickListener(this);
        btn4.setOnClickListener(this);
        btn5.setOnClickListener(this);
        btn6.setOnClickListener(this);
        btn7.setOnClickListener(this);
        btn8.setOnClickListener(this);
        btn9.setOnClickListener(this);
        btn0.setOnClickListener(this);
        btnPlus.setOnClickListener(this);
        btnMoins.setOnClickListener(this);
        btnMult.setOnClickListener(this);
        btnDiv.setOnClickListener(this);
        btnPoint.setOnClickListener(this);
        btnEgal.setOnClickListener(this);
        btnCE.setOnClickListener(this);
        btnModulo.setOnClickListener(this);
        btnC.setOnClickListener(this);
        btnErase.setOnClickListener(this);
        btnSigne.setOnClickListener(this);
        btn1x.setOnClickListener(this);
        btnX2.setOnClickListener(this);
        btnSqrt.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(secondNumber == false) {

            if (id == R.id.btn1) {
                temp1 = temp1 + "1";
                affichage.setText(temp1);
            }
            if (id == R.id.btn2) {
                temp1 = temp1 + "2";
                affichage.setText(temp1);

            }
            if (id == R.id.btn3) {
                temp1 = temp1 + "3";
                affichage.setText(temp1);

            }
            if (id == R.id.btn4) {
                temp1 = temp1 + "4";
                affichage.setText(temp1);

            }
            if (id == R.id.btn5) {
                temp1 = temp1 + "5";
                affichage.setText(temp1);

            }
            if (id == R.id.btn6) {
                temp1 = temp1 + "6";
                affichage.setText(temp1);

            }
            if (id == R.id.btn7) {
                temp1 = temp1 + "7";
                affichage.setText(temp1);
            }
            if (id == R.id.btn8) {
                temp1 = temp1 + "8";
                affichage.setText(temp1);
            }
            if (id == R.id.btn9) {
                temp1 = temp1 + "9";
                affichage.setText(temp1);
            }
            if (id == R.id.btn0) {
                temp1 = temp1 + "0";
                affichage.setText(temp1);
            }
        }else{
            if (id == R.id.btn1) {
                temp2 = temp2 + "1";
                affichage.setText(temp2);
            }
            if (id == R.id.btn2) {
                temp2 = temp2 + "2";
                affichage.setText(temp2);

            }
            if (id == R.id.btn3) {
                temp2 = temp2 + "3";
                affichage.setText(temp2);

            }
            if (id == R.id.btn4) {
                temp2 = temp2 + "4";
                affichage.setText(temp2);

            }
            if (id == R.id.btn5) {
                temp2 = temp2 + "5";
                affichage.setText(temp2);

            }
            if (id == R.id.btn6) {
                temp2 = temp2 + "6";
                affichage.setText(temp2);

            }
            if (id == R.id.btn7) {
                temp2 = temp2 + "7";
                affichage.setText(temp2);
            }
            if (id == R.id.btn8) {
                temp2 = temp2 + "8";
                affichage.setText(temp2);
            }
            if (id == R.id.btn9) {
                temp2 = temp2 + "9";
                affichage.setText(temp2);
            }
            if (id == R.id.btn0) {
                temp2 = temp2 + "0";
                affichage.setText(temp2);
            }

        }
        if(id == R.id.btnPlus){
            temp3 = 1;
            secondNumber = true;
            affichage.setText("+");
        }
        if(id == R.id.btnSub){
            temp3 = 2;
            secondNumber = true;
            affichage.setText("-");
        }
        if(id == R.id.btnMult){
            temp3 = 3;
            secondNumber = true;
            affichage.setText("x");
        }
        if(id == R.id.btnDiv){
            temp3 = 4;
            secondNumber = true;
            affichage.setText("÷");
        }
        if(id == R.id.btnEgal){
            if (temp1.isEmpty() || temp2.isEmpty()) {
                return;
            }
            if(temp3 == 1){
                double temp4 = Double.parseDouble(temp1) + Double.parseDouble(temp2);
                affichage.setText(String.valueOf(temp4));
            }
            if(temp3 == 2){
                double temp4 = Double.parseDouble(temp1) - Double.parseDouble(temp2);
                affichage.setText(String.valueOf(temp4));
            }
            if(temp3 == 3){
                double temp4 = Double.parseDouble(temp1) * Double.parseDouble(temp2);
                affichage.setText(String.valueOf(temp4));
            }
            if(temp3 == 4){
                Double temp4 = Double.parseDouble(temp1) / Double.parseDouble(temp2);
                affichage.setText(String.valueOf(temp4));
            }
            secondNumber = false;
            temp1 = "";
            temp2 = "";
            temp3 = 0;
        }
        if (id == R.id.btnC) {
            affichage.setText("0");
            temp1 = "";
            temp2 = "";
            temp3 = 0;
            secondNumber = false;
        }
        if (id == R.id.btnCE) {
            if (secondNumber == false) {
                temp1 = "";
            } else {
                temp2 = "";
            }
            affichage.setText("0");
        }
        if (id == R.id.btnX2) {
            if (secondNumber == false) {

                if (temp1.isEmpty()) {
                    return;
                }
                Double temp4 = Double.parseDouble(temp1) * Double.parseDouble(temp1);
                temp1 = String.valueOf(temp4);
                affichage.setText(String.valueOf(temp4));

            }else{
                if(temp2.isEmpty()){
                    return;
                }
                Double temp4 = Double.parseDouble(temp2) * Double.parseDouble(temp2);
                temp2 = String.valueOf(temp4);
                affichage.setText(String.valueOf(temp4));
            }
        }
        if(id == R.id.btn1x) {
            if (secondNumber == false) {
                if (temp1.isEmpty()) {
                    return;
                } else if (temp1.equals("0")) {
                    affichage.setText("Erreur division par 0");
                    return;

                } else {

                    Double temp4 = 1 / Double.parseDouble(temp1);
                    temp1 = String.valueOf(temp4);
                    affichage.setText(String.valueOf(temp4));
                }
            } else if (secondNumber == true) {
                if (temp2.isEmpty()) {
                    return;
                } else if (temp2.equals("0")) {
                    affichage.setText("Erreur division par 0");
                    return;
                } else {
                    Double temp0 = 1 / Double.parseDouble(temp2);
                    temp2 = String.valueOf(temp0);
                    affichage.setText(String.valueOf(temp0));
                }
            }
        }
        if (id == R.id.btnSqrt) {
            if (secondNumber == false) {
                if (temp1.isEmpty()) {
                    return;
                } else {
                    Double temp0 = Math.sqrt(Double.parseDouble(temp1));
                    temp1 = String.valueOf(temp0);
                    affichage.setText(String.valueOf(temp0));
                }
            } else if (secondNumber == true) {
                if (temp2.isEmpty()) {
                    return;
                } else {
                    Double temp4 = Math.sqrt(Double.parseDouble(temp2));
                    temp2 = String.valueOf(temp4);
                    affichage.setText(String.valueOf(temp4));
                }
            }
        }
        if(id == R.id.btnSigne) {
            if (secondNumber == false) {
                if(temp1.isEmpty()){
                    return;
                }else{
                    Double temp4 = Double.parseDouble(temp1);
                    temp4 = temp4 * -1;
                    temp1 = String.valueOf(temp4);
                    affichage.setText(String.valueOf(temp4));
                }
            }else{
                if(temp2.isEmpty()){
                    return;
                }else{
                    Double temp4 = Double.parseDouble(temp2);
                    temp4 = temp4 * -1;
                    temp2 = String.valueOf(temp4);
                    affichage.setText(String.valueOf(temp4));
                }
            }
        }
        if(id == R.id.btnErase){
            if(secondNumber == false){
                if(temp1.isEmpty()){
                    return;
                }else{
                    temp1 = temp1.substring(0,temp1.length()-1);
                    affichage.setText(temp1);
                }
            }else{
                if(temp2.isEmpty()){
                    return;
                }else{
                    temp2 = temp2.substring(0,temp2.length()-1);
                    affichage.setText(temp2);
                }
            }
        }
        if(id == R.id.btnModulo){
            if(secondNumber == false){
                if(temp1.isEmpty()){
                    return;
                }else{
                    Double temp4 = Double.parseDouble(temp1) / 100;
                    temp1 = String.valueOf(temp4);
                    affichage.setText(temp1);
                }
            }else{
                if(temp2.isEmpty()){
                    return;
                }else{
                    Double temp4 = Double.parseDouble(temp2) % 100;
                    temp2 = String.valueOf(temp4);
                    affichage.setText(temp2);
                }
            }

        }
        if(id == R.id.btnDot){
            if(secondNumber == false){
                if(temp1.contains(".")) {
                    return;
                }
                if(temp1.isEmpty()){
                    temp1 = "0.";
                    affichage.setText(temp1);
                }else{
                    temp1 = temp1 + "." ;
                    affichage.setText(temp1);
                }

            }else{
                if(temp2.contains(".")){
                    return;
                }
                if(temp2.isEmpty()){
                    temp2 = "0.";
                    affichage.setText(temp2);
                }else{
                    temp2 = temp2 + "." ;
                    affichage.setText(temp2);
                }
            }
        }






























    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mainmenue, menu);
        return true;
    }






    protected int getCalculatorLayout() {

        return R.layout.activity_main2;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        Class<?> destination;
        if (id == R.id.calc_standard) {
            destination = MainActivity2.class;
        } else if (id == R.id.calc_scientific) {
            destination = MainActivity3.class;
        } else if(id == R.id.devise){
destination = MainActivity4.class;
        }else {
        return super.onOptionsItemSelected(item);
    }
        if (getClass() != destination) {
            Intent intent = new Intent(this, destination);
            startActivity(intent);
        }
        return true;
    }
}
