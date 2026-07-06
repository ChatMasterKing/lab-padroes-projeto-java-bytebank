package one.digitalinnovation.gof.banco.facade;

import one.digitalinnovation.gof.banco.chain.ValidadorLimiteDiario;
import one.digitalinnovation.gof.banco.chain.ValidadorSaldoDisponivel;
import one.digitalinnovation.gof.banco.chain.ValidadorSaque;
import one.digitalinnovation.gof.banco.chain.ValidadorValorPositivo;
import one.digitalinnovation.gof.banco.model.ContaBancaria;
import one.digitalinnovation.gof.banco.model.ResultadoOperacao;

public class BancoFacade {

    private final ValidadorSaque cadeiaValidacao;

    public BancoFacade() {
        cadeiaValidacao = new ValidadorValorPositivo();
        cadeiaValidacao
                .linkCom(new ValidadorSaldoDisponivel())
                .linkCom(new ValidadorLimiteDiario());
    }

    public ResultadoOperacao sacar(ContaBancaria conta, int valorSaque) {
        ResultadoOperacao validacao = cadeiaValidacao.validar(conta, valorSaque);

        if (!validacao.isSucesso()) {
            return validacao;
        }

        int tarifa = conta.getPoliticaTarifa().calcularTarifa(valorSaque);
        int valorTotal = valorSaque + tarifa;
        conta.debitar(valorTotal);

        return ResultadoOperacao.sucesso(
                "Saque aprovado. Valor: R$ " + valorSaque
                        + ", tarifa: R$ " + tarifa
                        + ", saldo final: R$ " + conta.getSaldo());
    }
}
