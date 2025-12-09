package designpattern;

public class LogObserver implements Observer {

    @Override
    public void atualizar(Pedido pedido) {
        System.out.println("LOG: Pedido " + pedido.getCodigo() +
                " alterado para status " + pedido.getStatus());
    }
}
