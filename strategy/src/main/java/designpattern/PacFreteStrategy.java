package designpattern;

public class PacFreteStrategy implements FreteStrategy {

    @Override
    public double calcular(double pesoKg, double distanciaKm) {
        double custoFrete = 10.0 + (pesoKg * 1.5) + (distanciaKm * 0.10);
        System.out.println("Custo PAC: " + custoFrete);
        return custoFrete;
    }
}
