package modelDominio;

import java.io.Serializable;
import java.util.Date;

/*
 * Data de criação 01/03
 * @author Wanessa e Giulia
 */
public class Hospede extends Usuario implements Serializable {

    private static final long serialVersionUID = 123456789L;
    private Date dataNasc;

    public Hospede(Date dataNasc, int idUsuario, String nome, int celular, String codHash, int usuario, String email) {
        super(idUsuario, nome, celular, codHash, usuario, email);
        this.dataNasc = dataNasc;
    }

    public Hospede(Date dataNasc, String nome, int celular, String codHash, int usuario, String email) {
        super(nome, celular, codHash, usuario, email);
        this.dataNasc = dataNasc;
    }

    public Hospede(String email) {
        super(email);
    }

    public Hospede(Date dataNasc, int idUsuario) {
        super(idUsuario);
        this.dataNasc = dataNasc;
    }

    public Hospede(int idUsuario, String email) {
        super(idUsuario, email);
    }

    public Hospede(int idUsuario) {
        super(idUsuario);
    }

    public Date getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(Date dataNasc) {
        this.dataNasc = dataNasc;
    }

    @Override
    public String toString() {
        return "Hospede{" +
                "dataNasc=" + dataNasc +
                '}' + super.toString();
    }
}
