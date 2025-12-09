package designpattern;

public class Cliente {

    public static void main(String[] args) {
        Pedido pedido = new Pedido(2.5, 100.0);

        FreteStrategy fretePac = TabelaFrete.obterEstrategia(TipoFrete.PAC);
        pedido.definirFrete(fretePac);
        pedido.calcularFrete();

        FreteStrategy freteSedex = TabelaFrete.obterEstrategia(TipoFrete.SEDEX);
        pedido.definirFrete(freteSedex);
        pedido.calcularFrete();

        FreteStrategy freteTransportadora = TabelaFrete.obterEstrategia(TipoFrete.TRANSPORTADORA);
        pedido.definirFrete(freteTransportadora);
        pedido.calcularFrete();
    }
}
