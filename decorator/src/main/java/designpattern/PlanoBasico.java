package designpattern;

public class PlanoBasico implements Plano {

    @Override
    public String getDescricao() {
        return "Plano Básico";
    }

    @Override
    public double precoMensal() {
        return 29.90;
    }
}
