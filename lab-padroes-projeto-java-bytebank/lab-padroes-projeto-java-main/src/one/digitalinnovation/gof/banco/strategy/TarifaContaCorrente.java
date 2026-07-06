package one.digitalinnovation.gof.banco.strategy;

public class TarifaContaCorrente implements PoliticaTarifa {

    @Override
    public int calcularTarifa(int valorOperacao) {
        return 2;
    }

    @Override
    public String descricao() {
        return "Conta corrente: tarifa fixa de R$ 2";
    }
}
