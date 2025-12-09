package designpattern;

public class Pedido {

    private final double pesoKg;
    private final double distanciaKm;
    private FreteStrategy freteStrategy;

    public Pedido(double pesoKg, double distanciaKm) {
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void definirFrete(FreteStrategy freteStrategy) {
        this.freteStrategy = freteStrategy;
    }

    public double calcularFrete() {
        if (freteStrategy == null) {
            throw new IllegalStateException("Estratégia de frete não definida");
        }
        return freteStrategy.calcular(pesoKg, distanciaKm);
    }
}
