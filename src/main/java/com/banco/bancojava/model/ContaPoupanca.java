package com.banco.bancojava.model;
public class ContaPoupanca extends Conta {
    private boolean assinante;

    public ContaPoupanca(Cliente titular, double saldoInicial, boolean assinante) {
        super(titular, saldoInicial);
        this.assinante = assinante;
    }
    @Override
    public void sacar(double valor) {
        if (assinante) {
            if (valor > 0 && valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque de R$ " + valor + " realizado (Assinante: Isento de taxa).");
            } else {
                System.out.println("Saque negado: Saldo insuficiente.");
            }
        } else {
            double valorComTaxa = valor + 5.00;
            if (valor > 0 && valorComTaxa <= saldo) {
                saldo -= valorComTaxa;
                System.out.println("Saque de R$ " + valor + " realizado (Taxa de R$ 5,00 aplicada).");
            } else {
                System.out.println("Saque negado: Saldo insuficiente para o valor e a taxa.");
            }
        }
    }
    public void cobrarTaxaMensal() {
        if (assinante) {
            saldo -= 5.00;
            System.out.println("Taxa mensal de R$ 5,00 debitada do assinante.");
        }
    }
    @Override
    public void exibirInformacoes() {
        System.out.println("--- CONTA POUPAN\u00c7A ---");
        super.exibirInformacoes();
        System.out.println("Plano: " + (assinante ? "Assinante" : "Padr\u00e3o"));
    }
}