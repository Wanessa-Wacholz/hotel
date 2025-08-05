package modelDominio;

import java.io.Serializable;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 123456789L;
    private int idUsuario;
    private String nome;
    private int celular;
    private String codHash;
    private int usuario;
    private String email;

    public Usuario(int idUsuario, String nome, int celular, String codHash, int usuario, String email) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.celular = celular;
        this.codHash = codHash;
        this.usuario = usuario;
        this.email = email;
    }

    public Usuario(String nome, int celular, String codHash, int usuario, String email) {
        this.nome = nome;
        this.celular = celular;
        this.codHash = codHash;
        this.usuario = usuario;
        this.email = email;
    }

    public Usuario(String email, String codHash) {
        this.codHash = codHash;
        this.email = email;
    }

    public Usuario(int idUsuario, String email) {
        this.idUsuario = idUsuario;
        this.email = email;
    }

    public Usuario(String email) {
        this.email = email;
    }

    public Usuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCelular() {
        return celular;
    }

    public void setCelular(int celular) {
        this.celular = celular;
    }

    public String getCodHash() {
        return codHash;
    }

    public void setCodHash(String codHash) {
        this.codHash = codHash;
    }

    public int getUsuario() {
        return usuario;
    }

    public void setUsuario(int usuario) {
        this.usuario = usuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipoFuncionarioLiteral(){
        String retorno = "";
        if(this.usuario == 1){
            retorno = "Funcionário";
        }else if(this.usuario == 2){
            retorno = "Hospede";
        }
        return retorno;
    }
}
