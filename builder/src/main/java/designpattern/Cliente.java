package designpattern;

public class Cliente {

    public static void main(String[] args) {
        System.out.println("Configurando Relatorio 1 com Builder:");
        RelatorioConfig config1 = new RelatorioConfig.Builder("Vendas 2024", "admin")
                .comSubtitulo("Relatorio anual de vendas")
                .incluirCabecalho(true)
                .incluirRodape(false)
                .orientacao("PAISAGEM")
                .build();
        System.out.println(config1);

        System.out.println();
        System.out.println("Configurando Relatorio 2 com valores padrao:");
        RelatorioConfig config2 = new RelatorioConfig.Builder("Estoque", "guest")
                .comSubtitulo("Itens por categoria")
                .build();
        System.out.println(config2);
    }
}
