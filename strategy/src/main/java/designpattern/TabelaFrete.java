package designpattern;

public class TabelaFrete {

    private TabelaFrete() {
    }

    public static FreteStrategy obterEstrategia(TipoFrete tipoFrete) {
        switch (tipoFrete) {
            case PAC:
                return new PacFreteStrategy();
            case SEDEX:
                return new SedexFreteStrategy();
            case TRANSPORTADORA:
                return new TransportadoraFreteStrategy();
            default:
                throw new IllegalArgumentException("Tipo de frete não suportado: " + tipoFrete);
        }
    }
}
