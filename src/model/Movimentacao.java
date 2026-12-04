package model;

import java.util.Date;

public class Movimentacao {

    private Integer id;
    private Date dataMovimentacao;
    private String status;
    private String endereco;

    private Pedido pedido;
    private Voluntario voluntario;

    public Movimentacao() {
    }

    public Movimentacao(Integer id, Date dataMovimentacao, String status, String endereco) {
        this.id = id;
        this.dataMovimentacao = dataMovimentacao;
        this.status = status;
        this.endereco = endereco;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(Date dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Voluntario getVoluntario() {
        return voluntario;
    }

    public void setVoluntario(Voluntario voluntario) {
        this.voluntario = voluntario;
    }
}
