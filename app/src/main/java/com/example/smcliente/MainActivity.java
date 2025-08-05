package com.example.smcliente;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.View;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

import controller.ConexaoSocketController;
import modelDominio.Hospede;
import modelDominio.Usuario;
import segInf.Hash;

public class MainActivity extends AppCompatActivity {
    EditText etMainUsuario, etMainSenha;
    TextView tvMainRecuperarSenha, tvMainCadastrar;
    Button bMainEntrar;
    InformacoesApp informacoesApp;
    Boolean resultadoConexao;
    Usuario usuario;
    String retornoHash;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        etMainSenha = findViewById(R.id.etMainSenha);
        etMainUsuario = findViewById(R.id.etMainUsuario);
        tvMainCadastrar = findViewById(R.id.tvMainCadastrar);
        tvMainRecuperarSenha = findViewById(R.id.tvMainRecuperarSenha);
        bMainEntrar = findViewById(R.id.bMainEntrar);

        informacoesApp = (InformacoesApp) getApplicationContext();

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                Log.d("teste", "vou chamar o cria conexão");
                resultadoConexao = conexaoSocket.criaConexao();
                Log.d("teste", "resultado: " + resultadoConexao);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (resultadoConexao == true) {
                            Toast.makeText(informacoesApp, "Conexão estabelecida com sucesso!", Toast.LENGTH_SHORT).show();
                            System.out.println("ok");
                        } else {
                            Toast.makeText(informacoesApp, "Erro: Não foi possível estabelecer conexão com o servidor!", Toast.LENGTH_SHORT).show();
                            System.out.println("nokk");
                        }
                    }
                });
            }
        });
        thread.start();

        bMainEntrar.setOnClickListener(new View.OnClickListener() {
            String msg = "Preencha o campo ";

            @Override
            public void onClick(View view) {
                if (!etMainUsuario.getText().equals("")) {
                    if (!etMainSenha.getText().equals("")) {
                        String email = etMainUsuario.getText().toString();
                        final String senha = etMainSenha.getText().toString();
                        usuario = new Usuario(email, senha); //ver como coloca o hash
                        Thread thread1 = new Thread(new Runnable() {
                            @Override
                            public void run() {
                                ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                                usuario = conexaoSocket.usuarioLogin(usuario.getEmail());
                                Hash h = new Hash();
                                try {
                                    retornoHash = h.criarHash(senha);
                                } catch (NoSuchAlgorithmException e) {
                                    e.printStackTrace();
                                } catch (NoSuchProviderException e) {
                                    e.printStackTrace();
                                }
                                if ((usuario.getCodHash().equals(retornoHash))) {
                                    final Hospede hospede = conexaoSocket.hospedeLogin(usuario.getIdUsuario());
                                    Hospede hospedeLogin = new Hospede(hospede.getDataNasc(), usuario.getIdUsuario(), usuario.getNome(), usuario.getCelular(), usuario.getCodHash(), usuario.getUsuario(), usuario.getEmail());

                                    informacoesApp.setHospedeLogado(hospedeLogin);
                                    informacoesApp.setUsuarioLogado(usuario);
                                    Intent it = new Intent(MainActivity.this, MenuActivity.class);
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            limpaCampos();
                                        }
                                    });
                                    startActivity(it);
                                    finish();
                                } else {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Toast.makeText(informacoesApp, "Usuário e senha não conferem!", Toast.LENGTH_SHORT).show();
                                            limpaCampos();
                                        }
                                    });
                                }
                            }
                        });
                        thread1.start();

                    } else {
                        etMainSenha.setError(msg + "senha");
                        etMainSenha.requestFocus();
                    }
                } else {
                    etMainUsuario.setError(msg + "email");
                    etMainUsuario.requestFocus();
                }
            }
        });

        tvMainCadastrar.setClickable(true);
        tvMainCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MainActivity.this, CadastraUsuarioActivity.class);
                it.putExtra("acao", 0);
                startActivity(it);
            }
        });

        tvMainRecuperarSenha.setClickable(true);
        tvMainRecuperarSenha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String msg = "Preencha o campo ";
                if (!etMainUsuario.getText().equals("")) {
                    if (!etMainSenha.getText().equals("")) {
                        usuario = new Usuario(etMainUsuario.getText().toString(), etMainSenha.getText().toString());
                        Intent it = new Intent(MainActivity.this, RecuperaSenhaActivity.class);
                        it.putExtra("acao", 3);
                        it.putExtra("usuario", usuario);
                        startActivity(it);
                    } else {
                        etMainSenha.requestFocus();
                        etMainSenha.setError(msg + "senha");
                    }
                } else {
                    etMainUsuario.requestFocus();
                    etMainUsuario.setError(msg + "email");
                }
            }
        });
    }

    public void limpaCampos() {
        etMainSenha.setText("");
        etMainUsuario.setText("");
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_settings) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
