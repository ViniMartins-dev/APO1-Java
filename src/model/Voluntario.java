package model;

import java.util.Date;

public class Voluntario {

    private Integer id;
    private String nome;
    private String telefone;
    private String email;
    private String endereco;
    private Date escala;

    public Voluntario() {
    }

    public Voluntario(Integer id, String nome, String telefone, String email, String endereco, Date escala) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
        this.escala = escala;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Date getEscala() {
        return escala;
    }

    public void setEscala(Date escala) {
        this.escala = escala;
    }
}
