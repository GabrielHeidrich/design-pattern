package designpattern;

public class Cliente {

    public static void main(String[] args) {
        Plano planoBasico = new PlanoBasico();
        System.out.println("Plano 1:");
        System.out.println("Descricao: " + planoBasico.getDescricao());
        System.out.println("Preco: " + planoBasico.precoMensal());
        System.out.println();

        Plano planoHd = new PlanoHD(planoBasico);
        System.out.println("Plano 2:");
        System.out.println("Descricao: " + planoHd.getDescricao());
        System.out.println("Preco: " + planoHd.precoMensal());
        System.out.println();

        Plano planoFamiliaHd = new PlanoFamilia(planoHd);
        System.out.println("Plano 3:");
        System.out.println("Descricao: " + planoFamiliaHd.getDescricao());
        System.out.println("Preco: " + planoFamiliaHd.precoMensal());
        System.out.println();

        Plano planoCompleto = new PlanoSemAnuncios(planoFamiliaHd);
        System.out.println("Plano 4:");
        System.out.println("Descricao: " + planoCompleto.getDescricao());
        System.out.println("Preco: " + planoCompleto.precoMensal());
    }
}
