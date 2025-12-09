package designpattern;

public class RelatorioConfig {

    private final String titulo;
    private final String subtitulo;
    private final boolean incluirCabecalho;
    private final boolean incluirRodape;
    private final String orientacao;
    private final String usuario;

    private RelatorioConfig(Builder builder) {
        this.titulo = builder.titulo;
        this.subtitulo = builder.subtitulo;
        this.incluirCabecalho = builder.incluirCabecalho;
        this.incluirRodape = builder.incluirRodape;
        this.orientacao = builder.orientacao;
        this.usuario = builder.usuario;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getSubtitulo() {
        return subtitulo;
    }

    public boolean isIncluirCabecalho() {
        return incluirCabecalho;
    }

    public boolean isIncluirRodape() {
        return incluirRodape;
    }

    public String getOrientacao() {
        return orientacao;
    }

    public String getUsuario() {
        return usuario;
    }

    @Override
    public String toString() {
        return "RelatorioConfig{" +
                "titulo='" + titulo + '\'' +
                ", subtitulo='" + subtitulo + '\'' +
                ", incluirCabecalho=" + incluirCabecalho +
                ", incluirRodape=" + incluirRodape +
                ", orientacao='" + orientacao + '\'' +
                ", usuario='" + usuario + '\'' +
                '}';
    }

    public static class Builder {

        private final String titulo;
        private final String usuario;
        private String subtitulo;
        private boolean incluirCabecalho = true;
        private boolean incluirRodape = true;
        private String orientacao = "RETRATO";

        public Builder(String titulo, String usuario) {
            this.titulo = titulo;
            this.usuario = usuario;
        }

        public Builder comSubtitulo(String subtitulo) {
            this.subtitulo = subtitulo;
            return this;
        }

        public Builder incluirCabecalho(boolean incluirCabecalho) {
            this.incluirCabecalho = incluirCabecalho;
            return this;
        }

        public Builder incluirRodape(boolean incluirRodape) {
            this.incluirRodape = incluirRodape;
            return this;
        }

        public Builder orientacao(String orientacao) {
            this.orientacao = orientacao;
            return this;
        }

        public RelatorioConfig build() {
            return new RelatorioConfig(this);
        }
    }
}
