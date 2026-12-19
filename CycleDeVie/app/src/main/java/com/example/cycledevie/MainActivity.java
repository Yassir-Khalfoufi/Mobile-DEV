package com.example.cycledevie;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "CycleActivity";

    TextView txtEtat;
    Button btnTester, btnDeuxieme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtEtat = findViewById(R.id.txtEtat);
        btnTester = findViewById(R.id.btnTester);
        btnDeuxieme = findViewById(R.id.btnDeuxieme);

        Log.d(TAG, "onCreate()");

        txtEtat.setText("onCreate : Activity créée");

        btnTester.setOnClickListener(v -> {
            txtEtat.setText("Application en cours d'exécution");
        });

        btnDeuxieme.setOnClickListener(v -> {
            Intent i = new Intent(
                    MainActivity.this,
                    DeuxiemeActivity.class
            );
            startActivity(i);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart()");
        txtEtat.setText("onStart : Activity visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume()");
        txtEtat.setText("onResume : Activity active");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy()");
    }
}