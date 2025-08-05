package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

import controller.ConexaoSocketController;
import modelDominio.Usuario;
import segInf.Hash;

public class CodigoActivity extends AppCompatActivity {

    EditText etCodigoSenha, etCodigoConfirmaSenha;
    Button bCodigoEnviar, bCodigoCancelar;
    String email;
    int codigo, erro;
    InformacoesApp informacoesApp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_codigo);
        etCodigoConfirmaSenha = findViewById(R.id.etCodigoConfrimaSenha);
        etCodigoSenha = findViewById(R.id.etCodigoSenha);
        bCodigoEnviar = findViewById(R.id.bCodigoEnviar);
        bCodigoCancelar = findViewById(R.id.bCodigoCancelar);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        informacoesApp = (InformacoesApp) getApplicationContext();

        Intent it = getIntent();
        if(it != null && it.hasExtra("cod")){
            codigo = it.getIntExtra("cod", 0);
            email = it.getStringExtra("email");
        }

        bCodigoEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!etCodigoSenha.getText().equals("")){
                    if(!etCodigoConfirmaSenha.getText().equals("")){
                        final String senha = etCodigoSenha.getText().toString();
                        String confirmaSenha = etCodigoConfirmaSenha.getText().toString();
                        if(senha.equals(confirmaSenha)){
                            Thread thread1 = new Thread(new Runnable() {
                                @Override
                                public void run() {
                                    ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                                    Hash h = new Hash();
                                    String hash = null;
                                    try {
                                        hash = h.criarHash(senha);
                                    } catch (NoSuchAlgorithmException e) {
                                        e.printStackTrace();
                                    } catch (NoSuchProviderException e) {
                                        e.printStackTrace();
                                    }
                                    Usuario usuario = new Usuario(email, hash);
                                    erro = conexaoSocket.usuarioRecuperaSenha(usuario);
                                    if(erro == -1){
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Toast.makeText(informacoesApp, "Atualizou senha", Toast.LENGTH_SHORT).show();
                                                limpaCampos();
                                            }
                                        });
                                        finish();
                                    }
                                }
                            });
                            thread1.start();
                        }else{
                            Toast.makeText(CodigoActivity.this, "As senhas precisam ser iguais", Toast.LENGTH_SHORT).show();
                            etCodigoConfirmaSenha.requestFocus();
                        }
                    }else{
                        etCodigoConfirmaSenha.setError("Preencha o campo confirmar senha");
                        etCodigoConfirmaSenha.requestFocus();
                    }
                }else{
                    etCodigoSenha.setError("Preencha o campo senha");
                    etCodigoSenha.requestFocus();
                }
            }
        });

        bCodigoCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    public void limpaCampos(){
        etCodigoConfirmaSenha.setText("");
        etCodigoSenha.setText("");
    }

}
