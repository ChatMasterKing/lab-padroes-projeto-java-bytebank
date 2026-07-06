package one.digitalinnovation.gof.banco.strategy;

public class TarifaContaPremium implements PoliticaTarifa {

    @Override
    public int calcularTarifa(int valorOperacao) {
        return 0;
    }

    @Override
    public String descricao() {
        return "Conta premium: isenta de tarifa";
    }
}
