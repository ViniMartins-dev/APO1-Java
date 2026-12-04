package model;

import java.util.Date;

public class Doacao extends Pedido {

    private Date dataAgendada;

    private Doador doador;

    public Doacao() {
    }

    public Doacao(Integer id, String status, Date dataAgendada) {
        super(id, status);
        this.dataAgendada = dataAgendada;
    }

    public Date getDataAgendada() {
        return dataAgendada;
    }

    public void setDataAgendada(Date dataAgendada) {
        this.dataAgendada = dataAgendada;
    }

    public Doador getDoador() {
        return doador;
    }

    public void setDoador(Doador doador) {
        this.doador = doador;
    }
}
