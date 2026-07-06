package one.digitalinnovation.gof.banco.chain;

import one.digitalinnovation.gof.banco.model.ContaBancaria;
import one.digitalinnovation.gof.banco.model.ResultadoOperacao;
import one.digitalinnovation.gof.banco.singleton.ConfiguracaoBanco;

public class ValidadorLimiteDiario extends ValidadorSaque {

    @Override
    protected ResultadoOperacao validarRegra(ContaBancaria conta, int valorSaque) {
        int limite = ConfiguracaoBanco.getInstancia().getLimiteSaqueDiario();

        if (conta.getTotalSacadoNoDia() + valorSaque > limite) {
            return ResultadoOperacao.erro("Limite diario de saque excedido");
        }

        return ResultadoOperacao.sucesso("Limite diario disponivel");
    }
}
