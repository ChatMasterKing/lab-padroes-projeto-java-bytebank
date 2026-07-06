package one.digitalinnovation.gof;

import one.digitalinnovation.gof.banco.facade.BancoFacade;
import one.digitalinnovation.gof.banco.model.ContaBancaria;
import one.digitalinnovation.gof.banco.model.ResultadoOperacao;
import one.digitalinnovation.gof.banco.strategy.TarifaContaCorrente;
import one.digitalinnovation.gof.banco.strategy.TarifaContaPremium;
import one.digitalinnovation.gof.facade.Facade;
import one.digitalinnovation.gof.singleton.SingletonEager;
import one.digitalinnovation.gof.singleton.SingletonLazy;
import one.digitalinnovation.gof.singleton.SingletonLazyHolder;
import one.digitalinnovation.gof.strategy.Comportamento;
import one.digitalinnovation.gof.strategy.ComportamentoAgressivo;
import one.digitalinnovation.gof.strategy.ComportamentoDefensivo;
import one.digitalinnovation.gof.strategy.ComportamentoNormal;
import one.digitalinnovation.gof.strategy.Robo;

public class Test {

    public static void main(String[] args) {

        // Singleton

        SingletonLazy lazy = SingletonLazy.getInstancia();
        System.out.println(lazy);
        lazy = SingletonLazy.getInstancia();
        System.out.println(lazy);

        SingletonEager eager = SingletonEager.getInstancia();
        System.out.println(eager);
        eager = SingletonEager.getInstancia();
        System.out.println(eager);

        SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);
        lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);

        // Strategy

        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setComportamento(normal);
        robo.mover();
        robo.mover();
        robo.setComportamento(defensivo);
        robo.mover();
        robo.setComportamento(agressivo);
        robo.mover();
        robo.mover();
        robo.mover();

        // Facade

        Facade facade = new Facade();
        facade.migrarCliente("Venilton", "14801788");

        // Evolucao do projeto: Banco Digital usando padroes de projeto

        System.out.println("\n--- ByteBank Patterns ---");

        ContaBancaria conta = new ContaBancaria("Marcelo", 600, new TarifaContaCorrente());
        BancoFacade banco = new BancoFacade();

        imprimirResultado(banco.sacar(conta, 100));
        imprimirResultado(banco.sacar(conta, 550));

        conta.setPoliticaTarifa(new TarifaContaPremium());
        imprimirResultado(banco.sacar(conta, 200));
    }

    private static void imprimirResultado(ResultadoOperacao resultado) {
        System.out.println(resultado.getMensagem());
    }
}
