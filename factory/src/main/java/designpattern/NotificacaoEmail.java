package designpattern;

public class NotificacaoEmail implements Notificacao {

    private String emailDestino;

    @Override
    public void configurar(String destinatario) {
        this.emailDestino = destinatario;
        System.out.println("Configurando e-mail para: " + this.emailDestino);
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail para " + this.emailDestino + ": " + mensagem);
    }
}
