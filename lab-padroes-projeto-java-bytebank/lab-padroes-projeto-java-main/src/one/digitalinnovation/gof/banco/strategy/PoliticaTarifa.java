package one.digitalinnovation.gof.banco.strategy;

public interface PoliticaTarifa {

    int calcularTarifa(int valorOperacao);

    String descricao();
}
