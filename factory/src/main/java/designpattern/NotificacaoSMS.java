package designpattern;

public class NotificacaoSMS implements Notificacao {

    private String numeroTelefone;

    @Override
    public void configurar(String destinatario) {
        this.numeroTelefone = destinatario;
        System.out.println("Configurando SMS para: " + this.numeroTelefone);
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS para " + this.numeroTelefone + ": " + mensagem);
    }
}
