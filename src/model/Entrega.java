package model;

import java.sql.Time;
import java.util.Date;

public class Entrega extends Movimentacao {

    private Time horarioEntrega;
    private String quemRecebeu;

    public Entrega() {
    }

    public Entrega(Integer id, Date dataMovimentacao, String status, String endereco, Time horarioEntrega, String quemRecebeu) {
        super(id, dataMovimentacao, status, endereco);
        this.horarioEntrega = horarioEntrega;
        this.quemRecebeu = quemRecebeu;
    }

    public Time getHorarioEntrega() {
        return horarioEntrega;
    }

    public void setHorarioEntrega(Time horarioEntrega) {
        this.horarioEntrega = horarioEntrega;
    }

    public String getQuemRecebeu() {
        return quemRecebeu;
    }

    public void setQuemRecebeu(String quemRecebeu) {
        this.quemRecebeu = quemRecebeu;
    }
}
