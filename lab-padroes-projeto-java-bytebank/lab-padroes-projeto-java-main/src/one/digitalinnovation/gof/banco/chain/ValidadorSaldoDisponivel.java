package one.digitalinnovation.gof.banco.chain;

import one.digitalinnovation.gof.banco.model.ContaBancaria;
import one.digitalinnovation.gof.banco.model.ResultadoOperacao;

public class ValidadorSaldoDisponivel extends ValidadorSaque {

    @Override
    protected ResultadoOperacao validarRegra(ContaBancaria conta, int valorSaque) {
        int tarifa = conta.getPoliticaTarifa().calcularTarifa(valorSaque);
        int valorTotal = valorSaque + tarifa;

        if (valorTotal > conta.getSaldo()) {
            return ResultadoOperacao.erro("Saldo insuficiente para saque + tarifa");
        }

        return ResultadoOperacao.sucesso("Saldo suficiente");
    }
}
