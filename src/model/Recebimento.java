package model;

public class Recebimento extends Pedido {

    private String prioridade;
    private String motivo;

    private Beneficiario beneficiario;

    public Recebimento() {
    }

    public Recebimento(Integer id, String status, String prioridade, String motivo) {
        super(id, status);
        this.prioridade = prioridade;
        this.motivo = motivo;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Beneficiario getBeneficiario() {
        return beneficiario;
    }

    public void setBeneficiario(Beneficiario beneficiario) {
        this.beneficiario = beneficiario;
    }
}
