package modelDominio;

import java.io.Serializable;

public class Quarto implements Serializable{
    private static final long serialVersionUID = 123456789L;
    private int idQuarto;
    private int tipo;
    private int numero;
    private float valor;
    private String descricao;
    private int statusQuarto;
    private int andar;
    private byte[] imagem;

    public Quarto(int idQuarto, int tipo, int numero, float valor, String descricao, int statusQuarto, int andar, byte[] imagem) {
        this.idQuarto = idQuarto;
        this.tipo = tipo;
        this.numero = numero;
        this.valor = valor;
        this.descricao = descricao;
        this.statusQuarto = statusQuarto;
        this.andar = andar;
        this.imagem = imagem;
    }

    public Quarto(int tipo, int numero, float valor, String descricao, int statusQuarto, int andar, byte[] imagem) {
        this.tipo = tipo;
        this.numero = numero;
        this.valor = valor;
        this.descricao = descricao;
        this.statusQuarto = statusQuarto;
        this.andar = andar;
        this.imagem = imagem;
    }

    public Quarto(int idQuarto, int statusQuarto) {
        this.idQuarto = idQuarto;
        this.statusQuarto = statusQuarto;
    }

    public Quarto(int idQuarto) {
        this.idQuarto = idQuarto;
    }

    public int getIdQuarto() {
        return idQuarto;
    }

    public void setIdQuarto(int idQuarto) {
        this.idQuarto = idQuarto;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public int getNumero() {
        return numero;
    }

    public byte[] getImagem() {
        return imagem;
    }

    public void setImagem(byte[] imagem) {
        this.imagem = imagem;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public float getValor() {
        return valor;
    }

    public void setValor(float valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getStatusQuarto() {
        return statusQuarto;
    }

    public void setStatusQuarto(int statusQuarto) {
        this.statusQuarto = statusQuarto;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public String getTipoLiteral(){
        String tipo = "";
        if(this.tipo == 0){
            tipo = "Standart";
        }else if(this.tipo == 1){
            tipo = "Master";
        }else if(this.tipo == 2){
            tipo = "Deluxe";
        }
        return tipo;
    }

    public String getStatusLiteral(){
        String status = "";
        if(this.statusQuarto == 0){
            status = "Disponível";
        }else if(this.statusQuarto == 1){
            status = "Ocupado";
        }else if(this.statusQuarto == 2){
            status = "Em limpeza";
        }
        return status;
    }
}
