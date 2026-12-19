package com.example.calculatricemvc.controller;

import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;

import ma.ofppt.calculatricemvc.model.Calcul;

public class CalculController {

    private EditText txtN1;
    private EditText txtN2;
    private TextView txtResultat;
    private Button btnCalculer;

    private Calcul model;

    public CalculController(
            EditText n1,
            EditText n2,
            TextView resultat,
            Button bouton) {

        txtN1 = n1;
        txtN2 = n2;
        txtResultat = resultat;
        btnCalculer = bouton;

        model = new Calcul();

        btnCalculer.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        calculer();
                    }
                }
        );
    }

    private void calculer() {

        String s1 = txtN1.getText().toString();
        String s2 = txtN2.getText().toString();

        if (s1.isEmpty() || s2.isEmpty()) {
            txtResultat.setText("Veuillez saisir les deux nombres");
            return;
        }

        try {
            double a = Double.parseDouble(s1);
            double b = Double.parseDouble(s2);

            double resultat = model.addition(a, b);

            txtResultat.setText("Résultat : " + resultat);

        } catch (NumberFormatException e) {
            txtResultat.setText("Saisie invalide");
        }
    }
}