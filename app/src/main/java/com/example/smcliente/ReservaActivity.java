package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import android.view.View;

public class ReservaActivity extends AppCompatActivity {

    CardView cvReservaQuartosStandart, cvReservaQuartosMaster, cvReservaQuartosDeluxe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserva);
        //rvReservaQuartos = (ListView) findViewById(R.id.rvReservaQuartos);
        cvReservaQuartosDeluxe = (CardView) findViewById(R.id.cvReservaQuartosDeluxe);
        cvReservaQuartosStandart = (CardView) findViewById(R.id.cvReservaQuartosStandart);
        cvReservaQuartosMaster = (CardView) findViewById(R.id.cvReservaQuartosMaster);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        cvReservaQuartosStandart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(ReservaActivity.this, EscolhaQuartoActivity.class);
                it.putExtra("quarto", 0);
                startActivity(it);
            }
        });

        cvReservaQuartosMaster.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(ReservaActivity.this, EscolhaQuartoActivity.class);
                it.putExtra("quarto", 1);
                startActivity(it);
            }
        });

        cvReservaQuartosDeluxe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(ReservaActivity.this, EscolhaQuartoActivity.class);
                it.putExtra("quarto", 2);
                startActivity(it);
            }
        });

    }

}
