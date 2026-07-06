package one.digitalinnovation.gof.banco.model;

import one.digitalinnovation.gof.banco.strategy.PoliticaTarifa;

public class ContaBancaria {

    private final String titular;
    private int saldo;
    private int totalSacadoNoDia;
    private PoliticaTarifa politicaTarifa;

    public ContaBancaria(String titular, int saldoInicial, PoliticaTarifa politicaTarifa) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.politicaTarifa = politicaTarifa;
    }

    public String getTitular() {
        return titular;
    }

    public int getSaldo() {
        return saldo;
    }

    public int getTotalSacadoNoDia() {
        return totalSacadoNoDia;
    }

    public PoliticaTarifa getPoliticaTarifa() {
        return politicaTarifa;
    }

    public void setPoliticaTarifa(PoliticaTarifa politicaTarifa) {
        this.politicaTarifa = politicaTarifa;
    }

    public void depositar(int valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public void debitar(int valorTotal) {
        saldo -= valorTotal;
        totalSacadoNoDia += valorTotal;
    }
}
