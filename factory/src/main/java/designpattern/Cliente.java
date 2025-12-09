package designpattern;

public class Cliente {

    public static void main(String[] args) {
        ServicoNotificacao servico = new ServicoNotificacao();

        servico.enviarNotificacao(
                TipoNotificacao.EMAIL,
                "gabriel@gmail.com",
                "Olá!"
        );

        servico.enviarNotificacao(
                TipoNotificacao.SMS,
                "+5599999999",
                "Oi!"
        );

        servico.enviarNotificacao(
                TipoNotificacao.PUSH,
                "DEVICE-123",
                "Notificação push!"
        );
    }
}
