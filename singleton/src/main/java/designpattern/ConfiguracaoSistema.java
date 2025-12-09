package designpattern;

public class ConfiguracaoSistema {

    private static ConfiguracaoSistema instancia;

    private String ambiente;
    private String urlBancoDados;
    private String usuarioBancoDados;

    private ConfiguracaoSistema() {
        this.ambiente = "DESENVOLVIMENTO";
        this.urlBancoDados = "jdbc:mysql://localhost:3306/minha_base";
        this.usuarioBancoDados = "root";
    }

    public static ConfiguracaoSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoSistema();
        }
        return instancia;
    }

    public String getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(String ambiente) {
        this.ambiente = ambiente;
    }

    public String getUrlBancoDados() {
        return urlBancoDados;
    }

    public void setUrlBancoDados(String urlBancoDados) {
        this.urlBancoDados = urlBancoDados;
    }

    public String getUsuarioBancoDados() {
        return usuarioBancoDados;
    }

    public void setUsuarioBancoDados(String usuarioBancoDados) {
        this.usuarioBancoDados = usuarioBancoDados;
    }

    @Override
    public String toString() {
        return "ConfiguracaoSistema{" +
                "ambiente='" + ambiente + '\'' +
                ", urlBancoDados='" + urlBancoDados + '\'' +
                ", usuarioBancoDados='" + usuarioBancoDados + '\'' +
                '}';
    }
}
