package com.banco.bancojava.model;
public class ContaCorrente extends Conta {
    private final double limiteCredito = 500.00;
    public ContaCorrente(Cliente titular, double saldoInicial) {
        super(titular, saldoInicial);
    }
    @Override
    public void sacar(double valor) {
        double limiteMaximo = saldo + limiteCredito;
        if (valor > 0 && valor <= limiteMaximo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " aprovado na Conta Corrente.");
        } else {
            System.out.println("Saque negado: Limite excedido na Conta Corrente.");
        }
    }
    @Override
    public void exibirInformacoes() {
        System.out.println("--- CONTA CORRENTE ---");
        super.exibirInformacoes();
        System.out.println("Limite de Crédito Disponível: R$ " + limiteCredito);
    }
}