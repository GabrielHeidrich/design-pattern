package designpattern;

public class SedexFreteStrategy implements FreteStrategy {

    @Override
    public double calcular(double pesoKg, double distanciaKm) {
        double custoFrete = 25.0 + (pesoKg * 3.0) + (distanciaKm * 0.20);
        System.out.println("Custo SEDEX: " + custoFrete);
        return custoFrete;
    }
}
