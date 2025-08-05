package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;

import controller.ConexaoSocketController;
import modelDominio.Quarto;

public class EscolhaQuartoActivity extends AppCompatActivity {

    RecyclerView rvQuarto;
    QuartoAdapter quartoAdapter;
    InformacoesApp informacoesApp;
    ArrayList<Quarto> listaQuarto;
    int tipo;
    private static final String TAG = "EscolhaQuartoActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_escolha_quarto);
        rvQuarto = (RecyclerView) findViewById(R.id.rvQuartos);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Intent it = getIntent();

        informacoesApp = (InformacoesApp) getApplicationContext();
        if (it != null) {
            tipo = it.getIntExtra("quarto", 0);
            Log.d(TAG, "onCreate: " + tipo);
            Thread thread1 = new Thread(new Runnable() {
                @Override
                public void run() {
                    Log.d(TAG, "run: " + tipo);
                    ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                    listaQuarto = conexaoSocket.quartoGetListaQuartosStatusId(tipo, 0);
                    Log.d(TAG, "run: " + listaQuarto.size());
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(informacoesApp, "deu certo!", Toast.LENGTH_SHORT).show();
                            quartoAdapter = new QuartoAdapter(listaQuarto, trataCliqueItem);
                            rvQuarto.setLayoutManager(new LinearLayoutManager(EscolhaQuartoActivity.this));
                            rvQuarto.setItemAnimator(new DefaultItemAnimator());
                            rvQuarto.setAdapter(quartoAdapter);
                        }
                    });
                }
            });
            thread1.start();
        }
    }

    QuartoAdapter.QuartoOnClickListener trataCliqueItem = new QuartoAdapter.QuartoOnClickListener() {
        @Override
        public void onClickQuarto(View view, int position) {
            Quarto quarto = listaQuarto.get(position);
            Intent it = new Intent(EscolhaQuartoActivity.this, CadastraReservaActivity.class);
            it.putExtra("quarto", quarto);
            startActivity(it);
        }
    };

}
