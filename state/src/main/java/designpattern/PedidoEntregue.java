package designpattern;

public class PedidoEntregue implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        System.out.println("Pedido já está ENTREGUE, não pode avançar");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido ENTREGUE não pode ser cancelado");
    }

    @Override
    public String getNome() {
        return "ENTREGUE";
    }
}
