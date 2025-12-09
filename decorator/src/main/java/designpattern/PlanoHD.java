package designpattern;

public class PlanoHD extends PlanoDecorator {

    public PlanoHD(Plano planoBase) {
        super(planoBase);
    }

    @Override
    public String getDescricao() {
        return planoBase.getDescricao() + " + HD";
    }

    @Override
    public double precoMensal() {
        return planoBase.precoMensal() + 9.90;
    }
}
