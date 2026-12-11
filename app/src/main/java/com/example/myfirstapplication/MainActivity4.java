package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity4 extends AppCompatActivity implements View.OnClickListener {

    EditText montant;

    Button btnConvertir;

    TextView resultatEuro, resultatDollar, resultatLivre, resultatYen;

    double tauxEuro = 0.09;
    double tauxDollar = 0.10;
    double tauxLivre = 0.08;
    double tauxYen = 15;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main4);
        setTitle("Convertisseur de devises");

        montant = findViewById(R.id.montant);

        btnConvertir = findViewById(R.id.btnConvertir);

        resultatEuro = findViewById(R.id.resultatEuro);
        resultatDollar = findViewById(R.id.resultatDollar);
        resultatLivre = findViewById(R.id.resultatLivre);
        resultatYen = findViewById(R.id.resultatYen);

        btnConvertir.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnConvertir) {
            String nombre = montant.getText().toString();
            if (nombre.isEmpty()) {
                montant.setError("Saisis un montant valide");
                return;
            }
            double x = Double.parseDouble(nombre);

            double euro = x * tauxEuro;
            double dollar = x * tauxDollar;
            double livre = x * tauxLivre;
            double yen = x * tauxYen;

            resultatEuro.setText(String.valueOf(euro) + " EUR");
            resultatDollar.setText(String.valueOf(dollar) + " USD");
            resultatLivre.setText(String.valueOf(livre) + " GBP");
            resultatYen.setText(String.valueOf(yen) + " JPY");
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mainmenue, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        Class<?> destination;

        if (id == R.id.calc_standard) {
            destination = MainActivity2.class;
        } else if (id == R.id.calc_scientific) {
            destination = MainActivity3.class;
        } else if (id == R.id.devise) {
            destination = MainActivity4.class;
        } else {
            return super.onOptionsItemSelected(item);
        }

        if (getClass() != destination) {
            Intent intent = new Intent(this, destination);
            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP
            );
            startActivity(intent);
        }

        return true;
    }
}
