package com.example.smcliente;

import android.content.DialogInterface;
import android.os.Bundle;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.widget.Toast;

import java.sql.Date;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import controller.ConexaoSocketController;
import extra.FuncoesExtra;

public class Teste extends AppCompatActivity {

    InformacoesApp informacoesApp;
    int erro, id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teste);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
            }
        });

        informacoesApp = (InformacoesApp)getApplicationContext();


        /*id = 4;

            final AlertDialog.Builder alerta = new AlertDialog.Builder(Teste.this);
            alerta.setTitle("Excluir");
            alerta
                    .setMessage("Tem certeza que deseja excluir esta reserva?")
                    .setCancelable(false)
                    //testar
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
                                    if(erro == 0){
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Toast.makeText(informacoesApp, "Erro na comunicação com o servidor!",
                                                        Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                    }else if(erro > 0){
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Toast.makeText(informacoesApp, "Ocorreu uma erro ao excluir o registro: " + erro,
                                                        Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                    }else{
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
            alertDialog.show();*/

        FuncoesExtra fe = new FuncoesExtra();
        String str = "10:20";
        try{
            SimpleDateFormat formatador = new SimpleDateFormat("HH:mm");
            Date data = (Date) formatador.parse(str);
            Time time = new Time(data.getTime());
            int retorno = fe.calculaDisponibilidade(time);
            Toast.makeText(informacoesApp, "rertorno " + retorno, Toast.LENGTH_SHORT).show();
        }catch(ParseException e){

        }

    }

}
