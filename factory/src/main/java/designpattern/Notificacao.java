package designpattern;

public interface Notificacao {

    void configurar(String destinatario);

    void enviar(String mensagem);
}
