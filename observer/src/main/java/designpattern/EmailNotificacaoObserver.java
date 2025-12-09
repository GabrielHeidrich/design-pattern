package designpattern;

public class EmailNotificacaoObserver implements Observer {

    private final String emailDestino;

    public EmailNotificacaoObserver(String emailDestino) {
        this.emailDestino = emailDestino;
    }

    @Override
    public void atualizar(Pedido pedido) {
        System.out.println("Enviando e-mail para " + emailDestino +
                ": Pedido " + pedido.getCodigo() +
                " mudou para status " + pedido.getStatus());
    }
}
