package designpattern;

public class PedidoProcessando implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new PedidoEnviado());
        System.out.println("Pedido passou de PROCESSANDO → ENVIADO");
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.setEstado(new PedidoEntregue());
        System.out.println("Pedido PROCESSANDO cancelado (encerra fluxo)");
    }

    @Override
    public String getNome() {
        return "PROCESSANDO";
    }
}
