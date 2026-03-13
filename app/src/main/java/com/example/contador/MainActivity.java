package com.example.contador;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    //Define as variáves globais (objetos de tela)
    private int contador = 0;
    private TextView tvContador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincula os componentes XML com Java
        tvContador = findViewById(R.id.tvContador);
        Button btnInc = findViewById(R.id.btnIncrementar);
        Button btnDec = findViewById(R.id.btnDecrementar);

        //evento de click para incrementar
        btnInc.setOnClickListener(v ->{
            contador++;
            atualizarInterface();
        });

        //evento de click para decrementar
        btnDec.setOnClickListener(v ->{
            if(contador >0){
                contador--;
                atualizarInterface();
            }
        });
    }

    //metodo para centralizar e atualizar UI

    private void atualizarInterface(){
        tvContador.setText(String.valueOf(contador));

        // regra de mudança de cor ao atingir limite 10
        if(contador >=10){
            tvContador.setTextColor(Color.RED);
        }else{
            tvContador.setTextColor(Color.BLACK);
        }
        if(contador >=20){
            tvContador.setTextColor(Color.BLUE);
        }
        if(contador >=100){
            tvContador.setTextColor(Color.GREEN);
        }
    }
}