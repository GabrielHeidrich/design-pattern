package designpattern;

public class PlanoSemAnuncios extends PlanoDecorator {

    public PlanoSemAnuncios(Plano planoBase) {
        super(planoBase);
    }

    @Override
    public String getDescricao() {
        return planoBase.getDescricao() + " + Sem Anúncios";
    }

    @Override
    public double precoMensal() {
        return planoBase.precoMensal() + 7.90;
    }
}
