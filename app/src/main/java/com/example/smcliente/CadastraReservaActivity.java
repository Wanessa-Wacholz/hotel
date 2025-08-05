package com.example.smcliente;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.icu.text.SimpleDateFormat;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import controller.ConexaoSocketController;
import modelDominio.Quarto;
import modelDominio.Reserva;

public class CadastraReservaActivity extends AppCompatActivity {
    TextView tvReservaHora, tvReservaHoraAgendada, tvReservaData, tvReservaDataAgendada, tvReservaTotal, tvReservaValorHora, tvReservaNumeroQuarto, tvReservaQuarto;
    Button bReservaSalvar, bReservaCancelar;
    InformacoesApp informacoesApp;
    Spinner spReservaHora;
    int h, min, y, d, m;
    int  erro, hora, id, idReserva = -1;
    float teste;
    Date diaEntrada = null;
    Time horaEntrada = null;
    ArrayList<Quarto> listaQuarto;
    DatePickerDialog.OnDateSetListener setListener;
    Quarto quarto;
    Reserva reserva;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastra_reserva);
        tvReservaHora = findViewById(R.id.tvReservaHora);
        tvReservaHoraAgendada = findViewById(R.id.tvReservaHoraAgendada);
        tvReservaData = findViewById(R.id.tvReservaData);
        tvReservaDataAgendada = findViewById(R.id.tvReservaDataAgendada);
        tvReservaTotal = findViewById(R.id.tvReservaTotal);
        tvReservaValorHora = findViewById(R.id.tvReservaValorHora);
        tvReservaNumeroQuarto = findViewById(R.id.tvReservaNumeroQuarto);
        tvReservaQuarto = findViewById(R.id.tvReservaQuarto);
        spReservaHora = findViewById(R.id.spHoras);
        bReservaCancelar = findViewById(R.id.bReservaCancelar);
        bReservaSalvar = findViewById(R.id.bReservaSalvar);
        final Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ArrayAdapter adapter = ArrayAdapter.createFromResource(this, R.array.spHoras, R.layout.spinner_dropdown_item);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spReservaHora.setAdapter(adapter);

        informacoesApp = (InformacoesApp) getApplicationContext();
        Intent it = getIntent();

        if (it != null && it.hasExtra("quarto")) {
            quarto = (Quarto) it.getSerializableExtra("quarto");
            tvReservaNumeroQuarto.setText(String.valueOf(quarto.getNumero()));
            tvReservaValorHora.setText(String.valueOf(quarto.getValor()));
            tvReservaQuarto.setText(quarto.getTipoLiteral());
            id = quarto.getIdQuarto();
        }

        if (it != null && it.hasExtra("reserva")) {
            reserva = (Reserva) it.getSerializableExtra("reserva");
            String diaStr, horaStr;
            DateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
            diaStr = formatter.format(reserva.getData());
            formatter = new java.text.SimpleDateFormat("HH:mm");
            horaStr = formatter.format(reserva.getHoraEntrada());
            tvReservaHora.setText(horaStr);
            tvReservaData.setText(diaStr);
            tvReservaValorHora.setText(String.valueOf(reserva.getValorHora()));
            bReservaSalvar.setText("ATULIZAR RESERVA");
            idReserva = reserva.getIdReserva();
        }

        final Calendar calendar = Calendar.getInstance();
        y = calendar.get(Calendar.YEAR);
        m = calendar.get(Calendar.MONTH);
        d = calendar.get(Calendar.DAY_OF_MONTH);

        tvReservaData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(CadastraReservaActivity.this, android.R.style.Theme_Holo_Light_Dialog_MinWidth, setListener, y, m, d);
                datePickerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                datePickerDialog.show();
            }
        });

        setListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                y = year;
                m = month + 1;
                d = day;
                String data = d + "/" + m + "/" + y;
                tvReservaData.setText(data);
            }
        };

        tvReservaHora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TimePickerDialog timePickerDialog = new TimePickerDialog(CadastraReservaActivity.this, android.R.style.Theme_Holo_Light_Dialog_MinWidth, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker, int hora, int minuto) {
                        h = hora;
                        min = minuto;
                        String time = h + ":" + min;
                        SimpleDateFormat f24h = new SimpleDateFormat("HH:mm");
                        try {
                            Date data = f24h.parse(time);
                            SimpleDateFormat f12h = new SimpleDateFormat("hh:mm aa");
                            tvReservaHora.setText(f12h.format(data));
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }
                }, 12, 0, false
                );
                timePickerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                timePickerDialog.updateTime(h, min);
                timePickerDialog.show();
            }
        });

        bReservaSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String msgPreencha = "Preencha o campo ";
                String msgSelecione = "Seleciona o campo ";
                if (!tvReservaData.getText().equals("Escolher Data")) {
                    if (!tvReservaHora.getText().equals("Escolher Hora")) {
                        if (spReservaHora.getSelectedItemPosition() != -1) {
                            try {
                                DateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
                                diaEntrada = formatter.parse(tvReservaData.getText().toString());
                                formatter = new java.text.SimpleDateFormat("HH:mm");
                                Toast.makeText(informacoesApp, "hora " + tvReservaHora.getText(), Toast.LENGTH_SHORT).show();
                                Date data = formatter.parse(tvReservaHora.getText().toString());
                                Toast.makeText(informacoesApp, "DATA " + data, Toast.LENGTH_SHORT).show();

                                horaEntrada = new Time(data.getTime());

                            } catch (ParseException e) {
                                Toast.makeText(informacoesApp, "Erro " + e + " ao escolher data e hora", Toast.LENGTH_SHORT).show();
                            }

                            hora = Integer.parseInt((String) spReservaHora.getSelectedItem());

                            Toast.makeText(informacoesApp, "dia entrada " + diaEntrada + " hora entrada " + horaEntrada, Toast.LENGTH_SHORT).show();
                            teste = Float.parseFloat(tvReservaValorHora.getText().toString());


                            Thread thread = new Thread(new Runnable() {
                                @Override
                                public void run() {
                                    ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                                    Log.d("Teste", "ID reserva: " + idReserva);
                                    if (idReserva == -1) {
                                        //int idReserva, Time horaEntrada, Date data , float valorHora, int statusReserva, int qntdHoras, int idQuarto
                                        erro = conexaoSocket.reservaInserir(horaEntrada, diaEntrada, Float.parseFloat(tvReservaValorHora.getText().toString()), 0, hora, id, informacoesApp.getHospedeLogado().getIdUsuario());
                                        if(erro == -1){
                                            //int idQuarto, int tipo, int numero, float valor, String descricao, int status, int andar, byte[] imagem
                                            erro = conexaoSocket.quartoAlterar(quarto.getIdQuarto(), quarto.getTipo(), quarto.getNumero(), quarto.getValor(), quarto.getDescricao(), 1, quarto.getAndar(), quarto.getImagem());
                                        }
                                    } else {
                                        erro = conexaoSocket.reservaAlterar(idReserva, horaEntrada, diaEntrada, Float.parseFloat(tvReservaValorHora.getText().toString()), 1, hora, id, informacoesApp.getHospedeLogado().getIdUsuario());
                                    }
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
                                                Toast.makeText(informacoesApp, "Ocorreu um erro ao inserir o registro" + erro,
                                                        Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                    } else {
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Toast.makeText(informacoesApp, "Registro salvo com sucesso!",
                                                        Toast.LENGTH_SHORT).show();
                                                finish();
                                            }
                                        });
                                    }
                                }
                            });
                            thread.start();
                            Float total = Float.parseFloat(tvReservaValorHora.getText().toString()) * spReservaHora.getSelectedItemPosition() + 1;
                            tvReservaTotal.setText(String.valueOf(total));
                        } else {
                            spReservaHora.requestFocus();
                        }
                    } else {
                        tvReservaHora.requestFocus();
                        tvReservaHora.setError(msgSelecione + "hora");
                    }
                } else {
                    tvReservaData.requestFocus();
                    tvReservaData.setError(msgSelecione + "data");
                }
            }
        });

        bReservaCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

}
