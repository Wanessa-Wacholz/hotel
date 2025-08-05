package com.example.smcliente;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

import controller.ConexaoSocketController;
import extra.FuncoesExtra;
import modelDominio.Hospede;
import modelDominio.Usuario;
import segInf.Hash;

public class CadastraUsuarioActivity extends AppCompatActivity {
    EditText etCadastraNome, etCadastraSenha, etCadastraConfirmaSenha,
            etCadastraCelular, etCadastraEmail;
    TextView tvCadastraData;
    Button bCadastraCadastrar, bCadastraCancelar, bCadastraExclui;
    Usuario usuario;
    Hospede hospede;
    int erro, acao, id, celular, y, m, d;
    String nome, cpf, email, senha, confirmaSenha, msg, hash;
    Date dataNasc, data;
    DatePickerDialog.OnDateSetListener setListener;

    InformacoesApp informacoesApp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastra_usuario);
        etCadastraCelular = findViewById(R.id.etCadastraCelular);
        etCadastraConfirmaSenha = findViewById(R.id.etCadastraConfirmaSenha);
        etCadastraNome = findViewById(R.id.etCadastraNome);
        etCadastraSenha = findViewById(R.id.etCadastraSenha);
        etCadastraEmail = findViewById(R.id.etCadastraEmail);
        tvCadastraData = findViewById(R.id.tvCadastraData);
        bCadastraCadastrar = findViewById(R.id.bCadastraCadastrar);
        bCadastraCancelar = findViewById(R.id.bCadastraCancelar);
        bCadastraExclui = findViewById(R.id.bCadastraExclui);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        informacoesApp = (InformacoesApp) getApplicationContext();
        Intent it = getIntent();
        if (it != null && it.hasExtra("acao")) {
            acao = it.getIntExtra("acao", 0);
            Toast.makeText(informacoesApp, "acao " + acao, Toast.LENGTH_SHORT).show();

            if (acao == 0) {
                //cadastrar
                bCadastraExclui.setEnabled(false);
                bCadastraCadastrar.setText("Cadastrar");
            } else if (acao == 1) {
                //alterar
                Toast.makeText(this, "chegou", Toast.LENGTH_SHORT).show();
                bCadastraExclui.setEnabled(true);
                bCadastraCadastrar.setText("Atualizar");
                etCadastraNome.setText(informacoesApp.getUsuarioLogado().getNome());
                etCadastraCelular.setText(String.valueOf(informacoesApp.getHospedeLogado().getCelular()));
                etCadastraEmail.setText(informacoesApp.getHospedeLogado().getEmail());
                etCadastraNome.setText(informacoesApp.getHospedeLogado().getNome());
                String diaStr;
                DateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
                diaStr = formatter.format(informacoesApp.getHospedeLogado().getDataNasc());
                Toast.makeText(informacoesApp, "dia " + diaStr, Toast.LENGTH_SHORT).show();
                tvCadastraData.setText(diaStr);

                Toast.makeText(informacoesApp, "hospede " + informacoesApp.getHospedeLogado(), Toast.LENGTH_SHORT).show();

            } else if (acao == 2) {
                excluiConta();
            }
        }

        final Calendar calendar = Calendar.getInstance();
        y = calendar.get(Calendar.YEAR);
        m = calendar.get(Calendar.MONTH);
        d = calendar.get(Calendar.DAY_OF_MONTH);

        tvCadastraData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(CadastraUsuarioActivity.this, android.R.style.Theme_Holo_Light_Dialog_MinWidth, setListener, y, m, d);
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
                tvCadastraData.setText(data);
            }
        };


        Toast.makeText(informacoesApp, "aaaaaaaa: " + acao, Toast.LENGTH_SHORT).show();

        bCadastraCadastrar.setOnClickListener(new View.OnClickListener() {
            String msgPreencha = "Preencha o campo ";

            @Override
            public void onClick(View view) {
                if (!etCadastraNome.getText().equals("")) {
                    if (!etCadastraCelular.getText().equals("")) {
                        if (!etCadastraEmail.getText().equals("")) {
                            if (!etCadastraSenha.getText().equals("")) {
                                if (!etCadastraConfirmaSenha.getText().equals("")) {
                                    FuncoesExtra fe = new FuncoesExtra();
                                    nome = etCadastraNome.getText().toString();
                                    celular = Integer.parseInt(etCadastraCelular.getText().toString());
                                    email = etCadastraEmail.getText().toString();
                                    senha = etCadastraSenha.getText().toString();
                                    confirmaSenha = etCadastraConfirmaSenha.getText().toString();
                                    if (senha.equals(confirmaSenha)) {
                                        String retornoSenha = fe.testarSenha(senha);
                                        if (retornoSenha.equals("ok")) {
                                            /*colocar hash*/
                                            final Hash h = new Hash();
                                            try {
                                                hash = h.criarHash(senha);
                                            } catch (NoSuchAlgorithmException e) {
                                                e.printStackTrace();
                                            } catch (NoSuchProviderException e) {
                                                e.printStackTrace();
                                            }
                                            Toast.makeText(informacoesApp, "acao " + acao, Toast.LENGTH_SHORT).show();
                                            Thread thread = new Thread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                                                    if (acao == 0) {
                                                        usuario = new Usuario(nome, celular, hash, 2, email);
                                                        erro = conexaoSocket.usuarioInserir(usuario.getNome(), usuario.getCelular(), usuario.getCodHash(), 2, usuario.getEmail());
                                                        if (erro == -1) {
                                                            Usuario user = conexaoSocket.usuarioLogin(usuario.getEmail());
                                                            if (user != null) {
                                                                Hospede hospede = new Hospede(dataNasc, user.getIdUsuario());
                                                                erro = conexaoSocket.hospedeInserir(hospede);
                                                                runOnUiThread(new Runnable() {
                                                                    @Override
                                                                    public void run() {
                                                                        Toast.makeText(informacoesApp, "erro " + erro,
                                                                                Toast.LENGTH_SHORT).show();
                                                                    }
                                                                });
                                                                if (erro == -1) {
                                                                    runOnUiThread(new Runnable() {
                                                                        @Override
                                                                        public void run() {
                                                                            Toast.makeText(informacoesApp, "Cadastro efetuado com sucesso",
                                                                                    Toast.LENGTH_SHORT).show();
                                                                        }
                                                                    });
                                                                    informacoesApp.setHospedeLogado(hospede);
                                                                    Intent it = new Intent(CadastraUsuarioActivity.this, MenuActivity.class);
                                                                    startActivity(it);
                                                                    finish();
                                                                } else {
                                                                    runOnUiThread(new Runnable() {
                                                                        @Override
                                                                        public void run() {
                                                                            Toast.makeText(informacoesApp, "Cadastro deu erro",
                                                                                    Toast.LENGTH_SHORT).show();
                                                                        }
                                                                    });
                                                                }
                                                            }
                                                        }
                                                    } else if (acao == 1) {
                                                        erro = conexaoSocket.usuarioAlterar(informacoesApp.getHospedeLogado().getIdUsuario(), nome, celular, hash, 2, email);
                                                        if (erro == -1) {
                                                            erro = conexaoSocket.hospedeAlterar(dataNasc, informacoesApp.getHospedeLogado().getIdUsuario());
                                                            if (erro == -1) {
                                                                finish();
                                                            } else {
                                                                runOnUiThread(new Runnable() {
                                                                    @Override
                                                                    public void run() {
                                                                        Toast.makeText(informacoesApp, "Cadastro deu erro ao alterar " + erro,
                                                                                Toast.LENGTH_SHORT).show();
                                                                    }
                                                                });
                                                            }
                                                        }
                                                    }
                                                }
                                            });
                                            thread.start();
                                        } else {
                                            Toast.makeText(informacoesApp, retornoSenha, Toast.LENGTH_SHORT).show();
                                            etCadastraSenha.requestFocus();
                                        }
                                    } else {
                                        Toast.makeText(informacoesApp, "As senhas não são iguais", Toast.LENGTH_SHORT).show();
                                        etCadastraSenha.requestFocus();
                                    }
                                    try {
                                        DateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
                                        dataNasc = formatter.parse(tvCadastraData.getText().toString());
                                    } catch (ParseException e) {

                                    }
                                } else {
                                    etCadastraConfirmaSenha.setError(msgPreencha + "confirma senha");
                                    etCadastraConfirmaSenha.requestFocus();
                                }
                            } else {
                                etCadastraSenha.setError(msgPreencha + "senha");
                                etCadastraSenha.requestFocus();
                            }
                        } else {
                            etCadastraEmail.setError(msgPreencha + "email");
                            etCadastraEmail.requestFocus();
                        }
                    } else {
                        etCadastraCelular.setError(msgPreencha + "celular");
                        etCadastraCelular.requestFocus();
                    }
                } else {
                    etCadastraNome.setError(msgPreencha + "nome");
                    etCadastraNome.requestFocus();
                }
            }
        });

        bCadastraCancelar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        bCadastraExclui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                excluiConta();
            }
        });
    }

    public void limpaCampos() {
        etCadastraEmail.setText("");
        etCadastraCelular.setText("");
        etCadastraConfirmaSenha.setText("");
        etCadastraNome.setText("");
        etCadastraSenha.setText("");
    }

    public void excluiConta() {
        final AlertDialog.Builder alerta = new AlertDialog.Builder(this, android.R.style.Theme_Material_Dialog_Alert);
        alerta.setTitle("DELETAR CONTA");
        alerta
                .setIcon(R.drawable.ic_excluir)
                .setMessage("Tem certeza que deseja excluir o usuário de id " + informacoesApp.getUsuarioLogado().getIdUsuario() + " e email " + informacoesApp.getUsuarioLogado().getEmail() + " ?")
                .setCancelable(false)
                .setNegativeButton("Não", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog,
                                                int id) {
                                dialog.cancel();
                            }
                        };
                    }
                })
                .setPositiveButton("Sim", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        Thread thread = new Thread(new Runnable() {
                            @Override
                            public void run() {
                                ConexaoSocketController conexaoSocket = new ConexaoSocketController(informacoesApp);
                                erro = conexaoSocket.reservaExcluiTodas(informacoesApp.getHospedeLogado().getIdUsuario());
                                if (erro == -1) {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Toast.makeText(informacoesApp, "Reservas excluídas", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                    erro = conexaoSocket.hospedeExcluir(informacoesApp.getHospedeLogado().getIdUsuario());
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
                                                Toast.makeText(informacoesApp, "Hospede excluído com sucesso!",
                                                        Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                        erro = conexaoSocket.usuarioExcluir(informacoesApp.getHospedeLogado().getIdUsuario());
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
                                                    Toast.makeText(informacoesApp, "Usuário excluído com sucesso!",
                                                            Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                            finish();
                                        }
                                    }

                                } else {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Toast.makeText(informacoesApp, "Erro ao excluir reservas", Toast.LENGTH_SHORT).show();
                                        }
                                    });
                                }
                            }
                        });
                        thread.start();
                    }
                });
        AlertDialog alertDialog = alerta.create();
        alertDialog.show();
    }

}