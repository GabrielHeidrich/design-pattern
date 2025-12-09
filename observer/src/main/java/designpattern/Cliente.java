package designpattern;

public class Cliente {

    public static void main(String[] args) {
        Pedido pedido = new Pedido("PED-001");

        Observer observerEmail = new EmailNotificacaoObserver("cliente@exemplo.com");
        Observer observerLog = new LogObserver();

        pedido.adicionarObserver(observerEmail);
        pedido.adicionarObserver(observerLog);

        System.out.println("Alterando status para PROCESSANDO");
        pedido.alterarStatus(StatusPedido.PROCESSANDO);

        System.out.println();
        System.out.println("Alterando status para ENVIADO");
        pedido.alterarStatus(StatusPedido.ENVIADO);

        System.out.println();
        System.out.println("Removendo observador de log e alterando para ENTREGUE");
        pedido.removerObserver(observerLog);
        pedido.alterarStatus(StatusPedido.ENTREGUE);
    }
}
