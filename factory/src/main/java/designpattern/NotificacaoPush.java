package designpattern;

public class NotificacaoPush implements Notificacao {

    private String deviceId;

    @Override
    public void configurar(String destinatario) {
        this.deviceId = destinatario;
        System.out.println("Configurando push para: " + this.deviceId);
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando push para " + this.deviceId + ": " + mensagem);
    }
}
