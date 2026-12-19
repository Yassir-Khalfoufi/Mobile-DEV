package com.example.evlist;

import static android.content.ClipData.newIntent;
import android.content.Intent;
import android.widget.EditText;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
    Button btnMessage, btnConfirmation;
    Button btnChoix, btnSaisie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnMessage = findViewById(R.id.btnMessage);
        btnConfirmation = findViewById(R.id.btnConfirmation);
        btnChoix = findViewById(R.id.btnChoix);
        btnSaisie = findViewById(R.id.btnSaisie);

        btnMessage.setOnClickListener(v -> afficherMessage());
        btnConfirmation.setOnClickListener(v -> confirmation());
        btnChoix.setOnClickListener(v -> afficherChoix());
        btnSaisie.setOnClickListener(v -> saisirInformation());

        EditText editTextPrincipal = findViewById(R.id.nom);
        Button openActivity = findViewById(R.id.openActivity);
        openActivity.setOnClickListener(v -> {
            String nom = editTextPrincipal.getText().toString();
            Intent i = new Intent(MainActivity.this, MainActivity2.class);
            i.putExtra("nom", nom);
            startActivity(i);
        });
    }

    private void afficherMessage() {
        AlertDialog.Builder boite = new AlertDialog.Builder(this);
        boite.setTitle("Information");
        boite.setMessage("Bienvenue dans notre application Android !");
        boite.setPositiveButton("OK", null);
        boite.show();
    }

    private void confirmation() {
        AlertDialog.Builder boite = new AlertDialog.Builder(this);
        boite.setTitle("Confirmation");
        boite.setMessage("Voulez-vous vraiment quitter ?");
        boite.setPositiveButton("Oui", (dialog, which) -> {
            finish();
        });
        boite.setNegativeButton("Non", (dialog, which) -> {
            dialog.dismiss();
        });
        boite.show();
    }
    private void afficherChoix() {
        String[] choix = {"Java", "Kotlin", "Python"};
        AlertDialog.Builder boite = new AlertDialog.Builder(this);
        boite.setTitle("Proposer une liste de choix");
        boite.setItems(choix, (dialog, which) -> {
            AlertDialog.Builder resultat = new AlertDialog.Builder(this);
            resultat.setTitle("Votre choix");
            resultat.setMessage("Vous avez choisi : " + choix[which]);
            resultat.setPositiveButton("OK", null);
            resultat.show();
        });
        boite.show();
    }
    private void saisirInformation() {
        EditText input = new EditText(this);
        AlertDialog.Builder boite = new AlertDialog.Builder(this);
        boite.setTitle("Saisir une information");
        boite.setMessage("Entrez votre nom :");
        boite.setView(input);
        boite.setPositiveButton("Valider", (dialog, which) -> {
            String information = input.getText().toString();
            AlertDialog.Builder resultat = new AlertDialog.Builder(this);
            resultat.setTitle("Information saisie");
            resultat.setMessage("Votre nom est : " + information);
            resultat.setPositiveButton("OK", null);
            resultat.show();
        });
        boite.setNegativeButton("Annuler", null);
        boite.show();
    }
}