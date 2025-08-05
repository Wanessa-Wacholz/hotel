package controller;

import android.util.Log;

import com.example.smcliente.InformacoesApp;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.Time;
import java.util.ArrayList;
import java.util.Date;

import modelDominio.Hospede;
import modelDominio.Quarto;
import modelDominio.Reserva;
import modelDominio.Usuario;

public class ConexaoSocketController {
    InformacoesApp informacoesApp;
    private static final String TAG = "ConexaoSocketController";

    public ConexaoSocketController(InformacoesApp informacoesApp) {
        this.informacoesApp = informacoesApp;
    }

    public boolean criaConexao() {
        boolean resultado;
        try {
            informacoesApp.socket = new Socket("10.0.2.2", 12345);
            informacoesApp.out = new ObjectOutputStream(informacoesApp.socket.getOutputStream());
            informacoesApp.in = new ObjectInputStream(informacoesApp.socket.getInputStream());
            resultado = true;
        } catch (IOException ioe) {
            ioe.printStackTrace();
            resultado = false;
        }
        return resultado;
    }

    //USUARIO
    public int usuarioInserir(String nome, int celular, String hash, int tipoUsuario, String email) {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioInserir");
            Log.d(TAG, "usuarioInserir: entrou");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {

                Log.d(TAG, "usuarioInserir: mandou ok");
                Usuario usuario = new Usuario(nome, celular, hash, tipoUsuario, email);

                Log.d(TAG, "usuarioInserir: criou usuario");
                informacoesApp.out.writeObject(usuario);

                Log.d(TAG, "usuarioInserir: mandou usuario");
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao inserir um Usuario: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int usuarioAlterar(int idUsuario, String nome, int celular, String hash, int tipoUsuario, String email) {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioAlterar");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Usuario usuario = new Usuario(idUsuario, nome, celular, hash, tipoUsuario, email);
                informacoesApp.out.writeObject(usuario);
                return (int) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao alterar um Usuario: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int usuarioExcluir(int id) {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioExcluir");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Usuario usuario = new Usuario(id);
                informacoesApp.out.writeObject(usuario);
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao excluir um Usuario: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public ArrayList<Usuario> usuarioGetListaUsuarios() {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioGetListaUsuarios");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                return (ArrayList<Usuario>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os Usuarios: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Usuario> usuarioGetListaUsuariosNome(String nome) {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioGetListaUsuariosNome");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(nome);
                return (ArrayList<Usuario>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os Usuarios por nome: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Usuario> usuarioGetListaUsuariosEmail(String email) {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioGetListaUsuariosEmail");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(email);
                return (ArrayList<Usuario>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os Usuarios por email: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public Usuario usuarioLogin(String email) {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioLogin");
            Log.d(TAG, "usuarioLogin: enviei o comando login");
            msg = (String) informacoesApp.in.readObject();
            Log.d(TAG, "usuarioLogin: enviou o comando ok ou nok");
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(email);
                Log.d(TAG, "usuarioLogin: mandou o email");
                Usuario user = (Usuario) informacoesApp.in.readObject();
                Log.d(TAG, "usuarioLogin: recebeu objeto");
                //System.out.println("usuairo " + user.getEmail() +  " nome " + user.getNome());
                return (user);
            }
            return null;
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao logar"
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public boolean usuarioEnviaEmail(String email, int codigo){
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioEnviaEmail");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(email);
                msg = (String) informacoesApp.in.readObject();
                if(msg.equals("ok")){
                    informacoesApp.out.writeObject(codigo);
                    return (Boolean)informacoesApp.in.readObject();
                }
            }
            return false;
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao logar"
                    + ex.getMessage() + ".");
            return false;
        }
    }

    public int usuarioRecuperaSenha(Usuario usuario) {
        String msg;
        try {
            informacoesApp.out.writeObject("UsuarioRecuperaSenha");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(usuario);
                return (int) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao recuperar senha"
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    //QUARTO
    public int quartoInserir(int tipo, int numero, float valor, String descricao, int status, int andar, byte[] imagem) {
        String msg;
        try {
            informacoesApp.out.writeObject("QuartoInserir");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Quarto quarto = new Quarto(tipo, numero, valor, descricao, status, andar, imagem);
                informacoesApp.out.writeObject(quarto);
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao inserir um Quarto: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int quartoAlterar(int idQuarto, int tipo, int numero, float valor, String descricao, int status, int andar, byte[] imagem) {
        String msg;
        try {
            informacoesApp.out.writeObject("QuartoAlterar");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Quarto quarto = new Quarto(idQuarto, tipo, numero, valor, descricao, status, andar, imagem);
                informacoesApp.out.writeObject(quarto);
                return (int) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao alterar um Quarto: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int quartoExcluir(int id) {
        String msg;
        try {
            informacoesApp.out.writeObject("QuartoExcluir");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Quarto quarto = new Quarto(id);
                informacoesApp.out.writeObject(quarto);
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao excluir um Quarto: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public ArrayList<Quarto> quartoGetListaQuartos() {
        String msg;
        try {
            informacoesApp.out.writeObject("QuartoGetListaQuartos");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                return (ArrayList<Quarto>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os Quartos: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Quarto> quartoGetListaQuartosNumero(int numero) {
        String msg;
        try {
            informacoesApp.out.writeObject("QuartoGetListaQuartosNumero");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(numero);
                return (ArrayList<Quarto>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os Quartos por número: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Quarto> quartoGetListaQuartosAndar(int andar) {
        String msg;
        try {
            informacoesApp.out.writeObject("QuartoGetListaQuartosAndar");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(andar);
                return (ArrayList<Quarto>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os Quartos por tipo: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public Quarto quartoGetListaQuartosId (int id){
        String msg;
        try {
            Log.d("Teste", "Vou enviar o quarto Lista!");
            informacoesApp.out.writeObject("QuartoGetListaQuartosId");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(id);
                return (Quarto) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao pegar o objeto quarto por id: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Quarto> quartoGetListaQuartosStatusId(int tipo, int status) {
        String msg;
        try {
            informacoesApp.out.writeObject("QuartoGetListaQuartosStatusId");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(tipo);
                msg = (String) informacoesApp.in.readObject();
                if(msg.equals("ok")){
                    informacoesApp.out.writeObject(status);
                    return (ArrayList<Quarto>) informacoesApp.in.readObject();
                }
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os Quartos por status e tipo: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    //RESERVA
    public int reservaInserir(Time horaEntrada, Date data, float valorHora, int status, int qntdHoras, int idQuarto, int idUsuario) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaInserir");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Reserva reserva = new Reserva(horaEntrada, data, valorHora, status, qntdHoras, idQuarto, idUsuario);
                informacoesApp.out.writeObject(reserva);
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao inserir uma Reserva: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int reservaAlterar(int idReserva, Time horaEntrada, Date data, float valorHora, int status, int qntdHoras, int idQuarto, int idUsuario) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaAlterar");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Reserva reserva = new Reserva(idReserva, horaEntrada, data, valorHora, status, qntdHoras, idQuarto, idUsuario);
                informacoesApp.out.writeObject(reserva);
                return (int) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao alterar uma Reserva: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int reservaExcluir(int id) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaExcluir");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Reserva reserva = new Reserva(id);
                informacoesApp.out.writeObject(reserva);
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao excluir uma reserva: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int reservaExcluiTodas(int idUsuario) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaExcluiReservas");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(idUsuario);
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao excluir uma reserva: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public ArrayList<Reserva> reservaGetListaReservas(int idUsuario) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaGetListaReservas");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(idUsuario);
                return (ArrayList<Reserva>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar as Reservas: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Reserva> reservaGetListaReservasStatus(String nome) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaGetListaReservasStatus");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(nome);
                return (ArrayList<Reserva>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar as Reservas por nome: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Reserva> reservaGetListaReservasDataDia(int dia) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaGetListaReservasDataDia");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(dia);
                return (ArrayList<Reserva>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar as Reservas por nome: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Reserva> reservaGetListaReservasDataMes(int mes) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaGetListaReservasDataMes");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(mes);
                return (ArrayList<Reserva>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar as Reservas por nome: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Reserva> reservaGetListaReservasDataAno(int ano) {
        String msg;
        try {
            informacoesApp.out.writeObject("ReservaGetListaReservasDataAno");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(ano);
                return (ArrayList<Reserva>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar as Reservas por nome: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public int hospedeInserir(Hospede hospede) {
        String msg;
        try {
            System.out.println("entrou");
            informacoesApp.out.writeObject("HospedeInserir");
            System.out.println("mandou");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                System.out.println("entrou 2");
                Hospede h = new Hospede(hospede.getDataNasc(), hospede.getIdUsuario());
                informacoesApp.out.writeObject(h);
                System.out.println("mandou obj");
                return (Integer) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao inserir um Funcionário: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int hospedeAlterar(Date dataNasc, int idUsuario) {
        String msg;
        try {
            informacoesApp.out.writeObject("HospedeAlterar");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Hospede hospede = new Hospede(dataNasc, idUsuario);
                informacoesApp.out.writeObject(hospede);
                return (int) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao alterar um funcionário: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public int hospedeExcluir(int idReserva) {
        String msg;
        try {
            informacoesApp.out.writeObject("HospedeExcluir");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                Hospede hospede = new Hospede(idReserva);
                informacoesApp.out.writeObject(hospede);
                return (int) informacoesApp.in.readObject();
            }
            return 0;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao alterar um hospede: "
                    + ex.getMessage() + ".");
            return 0;
        }
    }

    public Hospede hospedeLogin(int idUsuario) {
        String msg;
        try {
            informacoesApp.out.writeObject("HospedeLogin");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(idUsuario);
                return (Hospede) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao logar"
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Hospede> hospedeGetListaHospedes() {
        String msg;
        try {
            informacoesApp.out.writeObject("HospedeGetListaHospedes");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                return (ArrayList<Hospede>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os hospedes: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Hospede> hospedeGetListaHospedesNome(String nome) {
        String msg;
        try {
            informacoesApp.out.writeObject("HospedeGetListaHospedesNome");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(nome);
                return (ArrayList<Hospede>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os hospedes por nome: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

    public ArrayList<Hospede> hospedeGetListaHospedesEmail(String email) {
        String msg;
        try {
            informacoesApp.out.writeObject("HospedeGetListaHospedesEmail");
            msg = (String) informacoesApp.in.readObject();
            if (msg.equals("ok")) {
                informacoesApp.out.writeObject(email);
                return (ArrayList<Hospede>) informacoesApp.in.readObject();
            }
            return null;

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Erro ao listar os hospedes por email: "
                    + ex.getMessage() + ".");
            return null;
        }
    }

}
