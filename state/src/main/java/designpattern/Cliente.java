package designpattern;

public class Cliente {

    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        System.out.println("Estado inicial: " + pedido.getEstadoNome());
        pedido.avancar();

        System.out.println("Estado atual: " + pedido.getEstadoNome());
        pedido.avancar();

        System.out.println("Estado atual: " + pedido.getEstadoNome());
        pedido.avancar();

        System.out.println("Estado atual: " + pedido.getEstadoNome());
        pedido.cancelar();
    }
}
