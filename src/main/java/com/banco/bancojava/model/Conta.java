package com.banco.bancojava.model;
public abstract class Conta implements Cofrinho {
    protected Cliente titular;
    protected double saldo;
    public Conta(Cliente titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }
    public void receberDeposito(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado. Saldo atual: R$ " +
                    this.saldo);
        }
    }
    public abstract void sacar(double valor);
    public void exibirInformacoes() {
        System.out.println("Titular: " + titular.getNome());
        System.out.println("Saldo atual: R$ " + saldo);
    }
    @Override
    public void render() {
        System.out.println("rendi 1%!");
    }
}