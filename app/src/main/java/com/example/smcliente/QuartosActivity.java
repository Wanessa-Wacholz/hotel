package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.widget.ImageView;
import android.widget.TextView;

import extra.FuncoesExtra;
import modelDominio.Quarto;

public class QuartosActivity extends AppCompatActivity {
    TextView tvConsultaTipo, tvConsultaNumero, tvConsultaAndar, tvConsultaDescricao, tvConsultaStatusQuarto,  tvConsultaValor;
    ImageView imConsultaImagem;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quartos);
        tvConsultaAndar = findViewById(R.id.tvConsultaAndar);
        tvConsultaDescricao = findViewById(R.id.tvConsultaDescricao);
        tvConsultaNumero = findViewById(R.id.tvConsultaNumero);
        tvConsultaStatusQuarto = findViewById(R.id.tvConsultaStatusQuarto);
        tvConsultaTipo = findViewById(R.id.tvConsultaTipo);
        tvConsultaValor = findViewById(R.id.tvConsultaValor);
        imConsultaImagem = (ImageView)findViewById(R.id.imConsultaImagem);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Intent it = getIntent();
        if(it != null){
            Quarto quarto = (Quarto)it.getSerializableExtra("quarto");
            tvConsultaAndar.setText(String.valueOf(quarto.getAndar()));
            tvConsultaDescricao.setText(quarto.getDescricao());
            tvConsultaNumero.setText(String.valueOf(quarto.getNumero()));
            tvConsultaStatusQuarto.setText(quarto.getStatusLiteral());
            tvConsultaTipo.setText(quarto.getTipoLiteral());
            tvConsultaValor.setText(String.valueOf(quarto.getValor()));
            FuncoesExtra fe = new FuncoesExtra();
            imConsultaImagem.setImageBitmap(fe.ByteArraytoBitmap(quarto.getImagem()));
        }
    }

}
