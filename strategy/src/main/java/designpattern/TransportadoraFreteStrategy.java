package designpattern;

public class TransportadoraFreteStrategy implements FreteStrategy {

    @Override
    public double calcular(double pesoKg, double distanciaKm) {
        double taxaBase = 50.0;
        double volume = pesoKg / 5.0;
        double custoFrete = taxaBase + (volume * 10.0) + (distanciaKm * 0.05);
        System.out.println("Custo Transportadora: " + custoFrete);
        return custoFrete;
    }
}
