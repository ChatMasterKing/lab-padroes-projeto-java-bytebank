package one.digitalinnovation.gof.banco.singleton;

public class ConfiguracaoBanco {

    private static class InstanceHolder {
        private static final ConfiguracaoBanco INSTANCIA = new ConfiguracaoBanco();
    }

    private final int limiteSaqueDiario;

    private ConfiguracaoBanco() {
        this.limiteSaqueDiario = 500;
    }

    public static ConfiguracaoBanco getInstancia() {
        return InstanceHolder.INSTANCIA;
    }

    public int getLimiteSaqueDiario() {
        return limiteSaqueDiario;
    }
}
