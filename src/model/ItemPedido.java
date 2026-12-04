package model;

import java.util.Date;

public class ItemPedido {

    private Integer id;
    private Date validade;
    private Integer quantidade;

    private Pedido pedido;
    private TipoItem tipoItem;

    public ItemPedido() {
    }

    public ItemPedido(Integer id, Date validade, Integer quantidade) {
        this.id = id;
        this.validade = validade;
        this.quantidade = quantidade;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getValidade() {
        return validade;
    }

    public void setValidade(Date validade) {
        this.validade = validade;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public TipoItem getTipoItem() {
        return tipoItem;
    }

    public void setTipoItem(TipoItem tipoItem) {
        this.tipoItem = tipoItem;
    }
}
