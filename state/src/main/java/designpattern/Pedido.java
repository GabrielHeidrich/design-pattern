package designpattern;

public class Pedido {

    private EstadoPedido estadoAtual;

    public Pedido() {
        this.estadoAtual = new PedidoNovo();
    }

    public void avancar() {
        estadoAtual.avancar(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }

    public void setEstado(EstadoPedido novoEstado) {
        this.estadoAtual = novoEstado;
    }

    public String getEstadoNome() {
        return estadoAtual.getNome();
    }
}
