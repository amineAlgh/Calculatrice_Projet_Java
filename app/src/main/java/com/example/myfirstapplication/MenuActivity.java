package com.example.myfirstapplication;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
public class MenuActivity extends AppCompatActivity {
    Button btnCalculatrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        setTitle("Menu");
        btnCalculatrice = findViewById(R.id.btnCalculatrice);
        btnCalculatrice.setOnClickListener( v -> {
            Intent intent = new Intent (MenuActivity.this,MainActivity2.class);
            startActivity(intent);
        });



    }
}
