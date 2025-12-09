package designpattern;

public class Cliente {

    public static void main(String[] args) {
        ConfiguracaoSistema cfg1 = ConfiguracaoSistema.getInstancia();
        ConfiguracaoSistema cfg2 = ConfiguracaoSistema.getInstancia();

        System.out.println("Configuração 1: " + cfg1);
        System.out.println("Configuração 2: " + cfg2);

        System.out.println("Mesma instância? " + (cfg1 == cfg2));

        cfg1.setAmbiente("PRODUCAO");

        System.out.println("Configuração 1 após mudança: " + cfg1);
        System.out.println("Configuração 2 após mudança: " + cfg2);
    }
}
