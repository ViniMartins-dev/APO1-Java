package model;

import java.util.Date;

public class Retirada extends Movimentacao {

    public Retirada() {
    }

    public Retirada(Integer id, Date dataMovimentacao, String status, String endereco) {
        super(id, dataMovimentacao, status, endereco);
    }
}
