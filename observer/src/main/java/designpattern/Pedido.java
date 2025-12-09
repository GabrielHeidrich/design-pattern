package designpattern;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private final String codigo;
    private StatusPedido status;
    private final List<Observer> observers = new ArrayList<>();

    public Pedido(String codigo) {
        this.codigo = codigo;
        this.status = StatusPedido.NOVO;
    }

    public String getCodigo() {
        return codigo;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void adicionarObserver(Observer observer) {
        observers.add(observer);
    }

    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    public void alterarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
        notificarObservers();
    }

    private void notificarObservers() {
        for (Observer observer : observers) {
            observer.atualizar(this);
        }
    }
}
