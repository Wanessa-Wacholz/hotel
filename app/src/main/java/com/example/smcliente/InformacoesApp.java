package com.example.smcliente;

import android.app.Application;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import modelDominio.Hospede;
import modelDominio.Usuario;

public class InformacoesApp extends Application {
    public Socket socket;
    public ObjectOutputStream out;
    public ObjectInputStream in;
    //private ArrayList<Reserva> listaReserva;
    private Usuario usuarioLogado;
    private Hospede hospedeLogado;

    @Override
    public void onCreate() {
        super.onCreate();
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public void setUsuarioLogado(Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    public Hospede getHospedeLogado() {
        return hospedeLogado;
    }

    public void setHospedeLogado(Hospede hospedeLogado) {
        this.hospedeLogado = hospedeLogado;
    }
}
