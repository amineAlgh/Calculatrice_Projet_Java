package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.graphics.Color;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    //Declarations des objets
    EditText etLogin, etPassword;
    Button btnValider;
    LinearLayout LinearLayout;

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
      etLogin = findViewById(R.id.etLogin);
      etPassword = findViewById(R.id.etPassword);
      btnValider = findViewById(R.id.btnValider);
    btnValider.setOnClickListener(v -> {
        String login = etLogin.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        if(login.isEmpty() || password.isEmpty()){
            Toast.makeText(MainActivity.this,"Veuillez remplire les champs",Toast.LENGTH_LONG).show();
        }else if(login.equals("admin") && password.equals("admin")){
            Intent intent = new Intent(MainActivity.this, MenuActivity.class);
            startActivity(intent);
        }else{
            Snackbar.make(v,"Login ou mot de passe incorrect",Snackbar.LENGTH_LONG).show();
        }
    });

    }

}
