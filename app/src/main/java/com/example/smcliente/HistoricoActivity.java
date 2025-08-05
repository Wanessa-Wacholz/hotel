package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;

import controller.ConexaoSocketController;
import modelDominio.Reserva;

public class HistoricoActivity extends AppCompatActivity {

    RecyclerView rvReserva;
    ReservaAdapter reservaAdapter;
    InformacoesApp informacoesApp;
    ArrayList<Reserva> listaReserva;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);
        rvReserva = findViewById(R.id.rvReserva);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        informacoesApp = (InformacoesApp) getApplicationContext();

        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                listaReserva = conexaoSocket.reservaGetListaReservas(informacoesApp.getHospedeLogado().getIdUsuario());
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(informacoesApp, "deu certo!", Toast.LENGTH_SHORT).show();
                        reservaAdapter = new ReservaAdapter(listaReserva, trataCliqueItem);
                        rvReserva.setLayoutManager(new LinearLayoutManager(HistoricoActivity.this));
                        rvReserva.setItemAnimator(new DefaultItemAnimator());
                        rvReserva.setAdapter(reservaAdapter);
                    }
                });
            }
        });
        thread1.start();
    }

    ReservaAdapter.ReservaOnClickListener trataCliqueItem = new ReservaAdapter.ReservaOnClickListener() {
        @Override
        public void onClickReserva(View view, int position) {
            Reserva reserva = listaReserva.get(position);
            Intent it = new Intent(HistoricoActivity.this, HistoricoDetalhadoActivity.class);
            it.putExtra("reserva", reserva);
            startActivity(it);
        }
    };
}
