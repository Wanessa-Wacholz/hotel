package com.example.smcliente;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

import controller.ConexaoSocketController;
import modelDominio.Quarto;

public class ConsultaActivity extends AppCompatActivity {
    RecyclerView rvConsultaQuartos;
    InformacoesApp informacoesApp;
    ArrayList<Quarto> listaQuartos;
    QuartoAdapter quartoAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consulta);
        rvConsultaQuartos = (RecyclerView) findViewById(R.id.rvConsultaQuartos);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        informacoesApp = (InformacoesApp) getApplicationContext();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        informacoesApp = (InformacoesApp) getApplicationContext();


            Thread thread1 = new Thread(new Runnable() {
                @Override
                public void run() {
                    ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                    listaQuartos = conexaoSocket.quartoGetListaQuartos();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(informacoesApp, "deu certo!", Toast.LENGTH_SHORT).show();
                            quartoAdapter = new QuartoAdapter(listaQuartos, trataCliqueItem);
                            rvConsultaQuartos.setLayoutManager(new LinearLayoutManager(ConsultaActivity.this));
                            rvConsultaQuartos.setItemAnimator(new DefaultItemAnimator());
                            rvConsultaQuartos.setAdapter(quartoAdapter);
                        }
                    });
                }
            });
            thread1.start();

    }

    QuartoAdapter.QuartoOnClickListener trataCliqueItem = new QuartoAdapter.QuartoOnClickListener() {
        @Override
        public void onClickQuarto(View view, int position) {
            Quarto quarto = listaQuartos.get(position);
            Intent it = new Intent(ConsultaActivity.this, QuartosActivity.class);
            it.putExtra("quarto", quarto);
            startActivity(it);
        }
    };

}