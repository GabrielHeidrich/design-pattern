package designpattern;

public abstract class PlanoDecorator implements Plano {

    protected final Plano planoBase;

    protected PlanoDecorator(Plano planoBase) {
        this.planoBase = planoBase;
    }

    @Override
    public String getDescricao() {
        return planoBase.getDescricao();
    }

    @Override
    public double precoMensal() {
        return planoBase.precoMensal();
    }
}
