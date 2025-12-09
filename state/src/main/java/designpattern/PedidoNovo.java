package designpattern;

public class PedidoNovo implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new PedidoProcessando());
        System.out.println("Pedido passou de NOVO → PROCESSANDO");
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.setEstado(new PedidoEntregue());
        System.out.println("Pedido NOVO cancelado (encerra fluxo)");
    }

    @Override
    public String getNome() {
        return "NOVO";
    }
}
