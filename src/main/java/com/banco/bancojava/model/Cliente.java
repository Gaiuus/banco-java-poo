package com.banco.bancojava.model;
public class Cliente {
    protected String nome;
    protected String cpf;
    protected String email;
    protected String telefone;
    public Cliente(String nome, String cpf, String email, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
    }
    public String getNome() {
        return nome;
    }
    public void exibirDadosCliente() {
        System.out.println("Cliente: " + nome + " | CPF: " + cpf);
    }
}