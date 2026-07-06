package one.digitalinnovation.gof.banco.chain;

import one.digitalinnovation.gof.banco.model.ContaBancaria;
import one.digitalinnovation.gof.banco.model.ResultadoOperacao;

public abstract class ValidadorSaque {

    private ValidadorSaque proximo;

    public ValidadorSaque linkCom(ValidadorSaque proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public ResultadoOperacao validar(ContaBancaria conta, int valorSaque) {
        ResultadoOperacao resultado = validarRegra(conta, valorSaque);

        if (!resultado.isSucesso()) {
            return resultado;
        }

        if (proximo == null) {
            return ResultadoOperacao.sucesso("Validacao concluida");
        }

        return proximo.validar(conta, valorSaque);
    }

    protected abstract ResultadoOperacao validarRegra(ContaBancaria conta, int valorSaque);
}
