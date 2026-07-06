package one.digitalinnovation.gof.banco.strategy;

public class TarifaInvestimento implements PoliticaTarifa {

    @Override
    public int calcularTarifa(int valorOperacao) {
        return Math.max(1, valorOperacao / 100);
    }

    @Override
    public String descricao() {
        return "Conta investimento: tarifa de 1% com minimo de R$ 1";
    }
}
