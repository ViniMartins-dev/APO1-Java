import java.util.Date;

import model.*;

public class App {

    public static void main(String[] args) {

        Doador doador = new Doador(1, "João Silva", "123456789", "joao@email.com", "Rua Exemplo, 123");

        Doacao doacao = new Doacao(1, "Pendente", new Date());
        doacao.setDoador(doador);

        TipoItem arroz = new TipoItem(1, "Arroz", "Pacote de 5kg", 0, 5, 50);

        ItemPedido item = new ItemPedido(1, new Date(), 10);
        item.setTipoItem(arroz);
        item.setPedido(doacao);

        System.out.println("Doador da doação: " + doacao.getDoador().getNome());
        System.out.println("Pedido do item: " + item.getPedido().getId());
        System.out.println("Tipo do item: " + item.getTipoItem().getNome());
    }
}