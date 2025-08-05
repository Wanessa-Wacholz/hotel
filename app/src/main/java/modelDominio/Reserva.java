package modelDominio;

import java.io.Serializable;
import java.sql.Time;
import java.util.Date;

public class Reserva implements Serializable {
    private static final long serialVersionUID = 123456789L;
    private int idReserva;
    private Time horaEntrada;
    private float valorHora;
    private int statusReserva;
    private int qntdHoras;
    private int idQuarto;
    private Date data;
    private int idUsuario;

    public Reserva(int idReserva, Time horaEntrada, Date data , float valorHora, int statusReserva, int qntdHoras, int idQuarto) {
        this.idReserva = idReserva;
        this.horaEntrada = horaEntrada;
        this.valorHora = valorHora;
        this.statusReserva = statusReserva;
        this.qntdHoras = qntdHoras;
        this.idQuarto = idQuarto;
        this.data = data;
    }

    public Reserva(int idReserva, Time horaEntrada, Date data , float valorHora, int statusReserva, int qntdHoras, int idQuarto, int idUsuario) {
        this.idReserva = idReserva;
        this.horaEntrada = horaEntrada;
        this.valorHora = valorHora;
        this.statusReserva = statusReserva;
        this.qntdHoras = qntdHoras;
        this.idQuarto = idQuarto;
        this.data = data;
        this.idUsuario = idUsuario;
    }

    public Reserva(Time horaEntrada, Date data , float valorHora, int statusReserva, int qntdHoras, int idQuarto, int idUsuario) {
        this.horaEntrada = horaEntrada;
        this.valorHora = valorHora;
        this.statusReserva = statusReserva;
        this.qntdHoras = qntdHoras;
        this.idQuarto = idQuarto;
        this.data = data;
        this.idUsuario = idUsuario;
    }

    public Reserva(int idReserva) {
        this.idReserva = idReserva;
    }

    //Date horaEntrada, Date data, float valorHora, int statusReserva, int qntdHoras, int idQuarto


    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Time getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(Time horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public float getValorHora() {
        return valorHora;
    }

    public void setValorHora(float valorHora) {
        this.valorHora = valorHora;
    }

    public int getStatusReserva() {
        return statusReserva;
    }

    public void setStatusReserva(int statusReserva) {
        this.statusReserva = statusReserva;
    }

    public int getQntdHoras() {
        return qntdHoras;
    }

    public void setQntdHoras(int qntdHoras) {
        this.qntdHoras = qntdHoras;
    }

    public int getIdQuarto() {
        return idQuarto;
    }

    public void setIdQuarto(int idQuarto) {
        this.idQuarto = idQuarto;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getStatusLiteral(){
        String retorno = "";
        if(this.statusReserva == 0){
            retorno = "Em andamento";
        }else if(this.statusReserva == 1){
            retorno = "Concluída";
        }else if(this.statusReserva == 2){
            retorno = "Cancelada";
        }
        return retorno;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva=" + idReserva +
                ", horaEntrada=" + horaEntrada +
                ", valorHora=" + valorHora +
                ", statusReserva=" + statusReserva +
                ", qntdHoras=" + qntdHoras +
                ", idQuarto=" + idQuarto +
                ", data=" + data +
                '}';
    }
}
