package designpattern;

public class ServicoNotificacao {

    public void enviarNotificacao(TipoNotificacao tipo,
                                  String destinatario,
                                  String mensagem) {

        Notificacao notificacao = NotificacaoFactory.criarNotificacao(tipo);

        notificacao.configurar(destinatario);

        notificacao.enviar(mensagem);
    }
}
