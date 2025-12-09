package designpattern;

public class NotificacaoFactory {

    private NotificacaoFactory() {
    }

    public static Notificacao criarNotificacao(TipoNotificacao tipo) {
        switch (tipo) {
            case EMAIL:
                return new NotificacaoEmail();
            case SMS:
                return new NotificacaoSMS();
            case PUSH:
                return new NotificacaoPush();
            default:
                throw new IllegalArgumentException("Tipo de notificação não suportado: " + tipo);
        }
    }
}
