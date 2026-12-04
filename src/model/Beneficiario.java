package model;

public class Beneficiario {

    private Integer id;
    private String nome;
    private String telefone;
    private String email;
    private String endereco;
    private String registroDocumento;

    public Beneficiario() {
    }

    public Beneficiario(Integer id, String nome, String telefone, String email, String endereco, String registroDocumento) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
        this.registroDocumento = registroDocumento;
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

    public String getRegistroDocumento() {
        return registroDocumento;
    }

    public void setRegistroDocumento(String registroDocumento) {
        this.registroDocumento = registroDocumento;
    }
}
