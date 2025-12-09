package designpattern;

public class PedidoEnviado implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new PedidoEntregue());
        System.out.println("Pedido passou de ENVIADO → ENTREGUE");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido ENVIADO não pode ser cancelado");
    }

    @Override
    public String getNome() {
        return "ENVIADO";
    }
}
