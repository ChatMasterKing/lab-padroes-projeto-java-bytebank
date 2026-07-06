package one.digitalinnovation.gof.banco.chain;

import one.digitalinnovation.gof.banco.model.ContaBancaria;
import one.digitalinnovation.gof.banco.model.ResultadoOperacao;

public class ValidadorValorPositivo extends ValidadorSaque {

    @Override
    protected ResultadoOperacao validarRegra(ContaBancaria conta, int valorSaque) {
        if (valorSaque <= 0) {
            return ResultadoOperacao.erro("Valor invalido para saque");
        }

        return ResultadoOperacao.sucesso("Valor valido");
    }
}
