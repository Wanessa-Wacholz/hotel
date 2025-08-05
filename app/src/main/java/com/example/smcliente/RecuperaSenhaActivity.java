package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Random;

import controller.ConexaoSocketController;
import modelDominio.Usuario;

public class RecuperaSenhaActivity extends AppCompatActivity {
    EditText etRecuperaSenhaCodigo;
    TextView tvRecuperaSenhaMensagem;
    Button bRecuperaSenhaEnviar, bRecuperaSenhaCancelar;
    InformacoesApp informacoesApp;
    Usuario usuario;
    int acao, cod;
    boolean retornoCod;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recupera_senha);
        etRecuperaSenhaCodigo = findViewById(R.id.etRecuperaSenhaCodigo);
        tvRecuperaSenhaMensagem = findViewById(R.id.tvRecuperaSenhaMensagem);
        bRecuperaSenhaEnviar = findViewById(R.id.bRecuperaSenhaEnviar);
        bRecuperaSenhaCancelar = findViewById(R.id.bRecuperaSenhaCancelar);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        informacoesApp = (InformacoesApp) getApplicationContext();
        Intent it = getIntent();
        if (it != null && it.hasExtra("usuario") && it.hasExtra("acao")) {
            usuario = (Usuario) it.getSerializableExtra("usuario");
            acao = it.getIntExtra("acao", 0);
            tvRecuperaSenhaMensagem.setText("Um código foi enviado para o email " + usuario.getEmail());
        }

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                Random random = new Random();
                cod = random.nextInt(1000000);
                retornoCod = conexaoSocket.usuarioEnviaEmail(usuario.getEmail(), cod);
                if (retornoCod == true) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(informacoesApp, "Enviou",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(informacoesApp, "Erro ao enviar email", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
        thread.start();

        bRecuperaSenhaEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!etRecuperaSenhaCodigo.getText().equals("")) {
                    if (retornoCod == true) {
                        if (cod == Integer.parseInt(etRecuperaSenhaCodigo.getText().toString())) {
                            Intent it = new Intent(RecuperaSenhaActivity.this, CodigoActivity.class);
                            it.putExtra("email", usuario.getEmail());
                            it.putExtra("cod", 4);
                            startActivity(it);
                            limpaCampos();
                        } else {
                            Toast.makeText(informacoesApp, "Código não confere",
                                    Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(informacoesApp, "Erro ao enviar email", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    etRecuperaSenhaCodigo.requestFocus();
                    etRecuperaSenhaCodigo.setError("Preencha o campo código");
                }
            }
        });
    }

    public void limpaCampos() {
        etRecuperaSenhaCodigo.setText("");
    }

}
