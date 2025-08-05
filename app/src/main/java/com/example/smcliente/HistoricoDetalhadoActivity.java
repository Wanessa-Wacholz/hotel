package com.example.smcliente;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.sql.Time;
import java.text.DateFormat;
import java.util.Date;

import controller.ConexaoSocketController;
import extra.FuncoesExtra;
import modelDominio.Quarto;
import modelDominio.Reserva;

public class HistoricoDetalhadoActivity extends AppCompatActivity {
    TextView
            tvHistoricoDetalhadoIdQuarto, tvHistoricoDetalhadoQntdHoras, tvHistoricoDetalhadoStatus, tvHistoricoDetalhadoValorHora,
            tvHistoricoDetalhadoHoraEntrada, tvHistoricoDetalhadoData, tvHistoricoDetalhadoId, tvHistoricoDetalhadoTipo,
            tvHistoricoDetalhadoNumero, tvHistoricoDetalhadoAndar, tvHistoricoDetalhadoDescricao, tvHistoricoDetalhadoStatusQuarto,
            tvHistoricoDetalhadoTotal;
    ImageView imagem;
    Button bHistoricoDetalhadoExcluir, bHistoricoDetalhadoAlterar, bHistoricoDetalhadoCancelar;
    InformacoesApp informacoesApp;
    Reserva reserva;
    Quarto quarto;
    int erro, id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico_detalhado);
        //reserva
        tvHistoricoDetalhadoData = findViewById(R.id.tvHistoricoDetalhadoData);
        tvHistoricoDetalhadoHoraEntrada = findViewById(R.id.tvHistoricoDetalhadoHoraEntrada);
        tvHistoricoDetalhadoId = findViewById(R.id.tvHistoricoDetalhadoId);
        tvHistoricoDetalhadoIdQuarto = findViewById(R.id.tvHistoricoDetalhadoIdQuarto);
        tvHistoricoDetalhadoQntdHoras = findViewById(R.id.tvHistoricoDetalhadoQntdHoras);
        tvHistoricoDetalhadoStatus = findViewById(R.id.tvHistoricoDetalhadoStatus);
        tvHistoricoDetalhadoValorHora = findViewById(R.id.tvHistoricoDetalhadoValorHora);
        //quarto
        tvHistoricoDetalhadoTipo = findViewById(R.id.tvHistoricoDetalhadoTipo);
        tvHistoricoDetalhadoNumero = findViewById(R.id.tvHistoricoDetalhadoNumero);
        tvHistoricoDetalhadoAndar = findViewById(R.id.tvHistoricoDetalhadoAndar);
        tvHistoricoDetalhadoDescricao = findViewById(R.id.tvHistoricoDetalhadoDescricao);
        tvHistoricoDetalhadoStatusQuarto = findViewById(R.id.tvHistoricoDetalhadoStatusQuarto);
        imagem = (ImageView) findViewById(R.id.imHistoricoDetalhadoImagem);
        tvHistoricoDetalhadoTotal = findViewById(R.id.tvHistoricoDetalhadoTotal);

        bHistoricoDetalhadoAlterar = findViewById(R.id.bHistoricoDetalhadoAlterar);
        bHistoricoDetalhadoExcluir = findViewById(R.id.bHistoricoDetalhadoExcluir);
        bHistoricoDetalhadoCancelar = findViewById(R.id.bHistoricoDetalhadoCancelar);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        informacoesApp = (InformacoesApp) getApplicationContext();

        Intent it = getIntent();
        if (it != null) {
            reserva = (Reserva) it.getSerializableExtra("reserva");
            id = reserva.getIdReserva();
            Toast.makeText(informacoesApp, "id " + id, Toast.LENGTH_SHORT).show();
            Date dia = reserva.getData();
            Time hora = (Time) reserva.getHoraEntrada();
            String diaStr, horaStr;
            DateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
            diaStr = formatter.format(dia);
            formatter = new java.text.SimpleDateFormat("HH:mm");
            horaStr = formatter.format(hora);

            //tvHistoricoDetalhadoHoraEntrada.setText(String.valueOf(reserva.getHoraEntrada()));
            tvHistoricoDetalhadoData.setText(diaStr);
            tvHistoricoDetalhadoHoraEntrada.setText(horaStr);
            tvHistoricoDetalhadoId.setText(String.valueOf(reserva.getIdReserva()));
            tvHistoricoDetalhadoIdQuarto.setText(String.valueOf(reserva.getIdQuarto()));
            tvHistoricoDetalhadoQntdHoras.setText(String.valueOf(reserva.getQntdHoras()));
            tvHistoricoDetalhadoStatus.setText(reserva.getStatusLiteral());
            tvHistoricoDetalhadoValorHora.setText(String.valueOf(reserva.getValorHora()));

        }

        if (it != null && it.hasExtra("reserva")) {
            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
                    ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                    quarto = conexaoSocket.quartoGetListaQuartosId(reserva.getIdQuarto());
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            tvHistoricoDetalhadoTipo.setText(quarto.getTipoLiteral());
                            tvHistoricoDetalhadoNumero.setText(String.valueOf(quarto.getNumero()));
                            tvHistoricoDetalhadoAndar.setText(String.valueOf(quarto.getAndar()));
                            tvHistoricoDetalhadoDescricao.setText(quarto.getDescricao());
                            tvHistoricoDetalhadoStatusQuarto.setText(quarto.getStatusLiteral());
                            FuncoesExtra fe = new FuncoesExtra();
                            imagem.setImageBitmap(fe.ByteArraytoBitmap(quarto.getImagem()));
                            tvHistoricoDetalhadoTotal.setText(String.valueOf(reserva.getValorHora() * reserva.getQntdHoras()));
                        }
                    });
                }
            });
            thread.start();
        }

        bHistoricoDetalhadoExcluir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final AlertDialog.Builder alerta = new AlertDialog.Builder(HistoricoDetalhadoActivity.this, android.R.style.Theme_Material_Dialog_Alert);
                alerta.setTitle("Excluir");
                alerta
                        .setMessage("Tem certeza que deseja excluir esta reserva?")
                        .setCancelable(false)
                        .setNegativeButton("Não", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {

                            }
                        })
                        .setPositiveButton("Sim", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Thread thread5 = new Thread(new Runnable() {
                                    @Override
                                    public void run() {
                                        ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                                        erro = conexaoSocket.reservaExcluir(id);
                                        if (erro == 0) {
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    Toast.makeText(informacoesApp, "Erro na comunicação com o servidor!",
                                                            Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                        } else if (erro > 0) {
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    Toast.makeText(informacoesApp, "Ocorreu uma erro ao excluir o registro: " + erro,
                                                            Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                        } else {
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    Toast.makeText(informacoesApp, "Registro excluído com sucesso!",
                                                            Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                            finish();
                                        }
                                    }
                                });
                                thread5.start();
                            }
                        });
                AlertDialog alertDialog = alerta.create();
                alertDialog.show();
            }
        });

        bHistoricoDetalhadoAlterar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(HistoricoDetalhadoActivity.this, CadastraReservaActivity.class);
                it.putExtra("reserva", reserva);
                it.putExtra("quarto", quarto);
                startActivity(it);
                finish();
            }
        });

        bHistoricoDetalhadoCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);

                        erro = conexaoSocket.reservaAlterar(reserva.getIdReserva(), reserva.getHoraEntrada(),
                                reserva.getData(), reserva.getValorHora(), 2, reserva.getQntdHoras(),
                                reserva.getIdQuarto(), reserva.getIdUsuario());

                        if (erro == 0) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(informacoesApp, "Erro na comunicação com o servidor!",
                                            Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else if (erro > 0) {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(informacoesApp, "Ocorreu um erro ao cancelar o registro" + erro,
                                            Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(informacoesApp, "Registro cancelado com sucesso!",
                                            Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            });
                        }
                    }
                });
                thread.start();
            }
        });

    }

}
