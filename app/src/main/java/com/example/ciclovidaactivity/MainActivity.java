package com.example.ciclovidaactivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "FibonacciMemoization";
    private TextView tvIndice;
    private TextView tvValor;
    private Button btnAvance;
    private Button btnRetroceso;

    private Map<Integer, Long> memo;
    private int indiceActual;
    private long operacionesCache;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvIndice = findViewById(R.id.tvIndice);
        tvValor = findViewById(R.id.tvValor);
        btnAvance = findViewById(R.id.btnAvance);
        btnRetroceso = findViewById(R.id.btnRetroceso);

        memo = new HashMap<>();
        indiceActual = 0;
        operacionesCache = 0;

        actualizarVista();

        btnAvance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                indiceActual++;
                actualizarVista();
            }
        });

        btnRetroceso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (indiceActual > 0) {
                    indiceActual--;
                    actualizarVista();
                } else {
                    Log.d(TAG, "No se puede decrementar: indiceActual = 0");
                }
            }
        });
    }

    private long obtenerFibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        if (memo.containsKey(n)) {
            Log.d(TAG, "Cache hit para F(" + n + ")");
            return memo.get(n);
        }
        Log.d(TAG, "Calculando F(" + n + ")");
        long valor = obtenerFibonacci(n - 1) + obtenerFibonacci(n - 2);
        memo.put(n, valor);
        return valor;
    }

    private void actualizarVista() {
        long resultado = obtenerFibonacci(indiceActual);
        tvIndice.setText("Término F(" + indiceActual + ")");
        tvValor.setText(String.valueOf(resultado));
        Log.d(TAG, "Mostrando F(" + indiceActual + ") = " + resultado);
        Log.d(TAG, "Tamaño del cache: " + memo.size() + " terminos almacenados");
    }
}