package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.widget.Button;

public class MenuActivity extends AppCompatActivity {
    Button bMenuReserva, bMenuHistorico, bMenuAlterarDados, bMenuExcluir, bMenuConsulta, bMenuSair;
    InformacoesApp informacoesApp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        bMenuAlterarDados = findViewById(R.id.bMenuAlterarDados);
        bMenuExcluir = findViewById(R.id.bMenuExcluir);
        bMenuHistorico = findViewById(R.id.bMenuHistorico);
        bMenuReserva = findViewById(R.id.bMenuReserva);
        bMenuConsulta = findViewById(R.id.bMenuConsulta);
        bMenuSair = findViewById(R.id.bMenuSair);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        informacoesApp = (InformacoesApp) getApplicationContext();

        bMenuReserva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MenuActivity.this, ReservaActivity.class);
                startActivity(it);
            }
        });

        bMenuAlterarDados.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MenuActivity.this, CadastraUsuarioActivity.class);
                it.putExtra("acao", 1);
                startActivity(it);
            }
        });

        bMenuExcluir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MenuActivity.this, CadastraUsuarioActivity.class);
                it.putExtra("acao", 2);
                startActivity(it);
            }
        });

        bMenuHistorico.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MenuActivity.this, HistoricoActivity.class);
                startActivity(it);
            }
        });

        bMenuConsulta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MenuActivity.this, ConsultaActivity.class);
                startActivity(it);
            }
        });

        bMenuSair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MenuActivity.this, MainActivity.class);
                startActivity(it);
                finish();
            }
        });
    }

}
