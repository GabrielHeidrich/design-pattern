package designpattern;

public class PlanoFamilia extends PlanoDecorator {

    public PlanoFamilia(Plano planoBase) {
        super(planoBase);
    }

    @Override
    public String getDescricao() {
        return planoBase.getDescricao() + " + Família";
    }

    @Override
    public double precoMensal() {
        return planoBase.precoMensal() + 14.90;
    }
}
