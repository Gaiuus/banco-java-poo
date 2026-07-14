package com.banco.bancojava.model;
public class Associado extends Cliente implements Cofrinho {
    public Associado(String nome, String cpf, String email, String telefone) {
        super(nome, cpf, email, telefone);
    }
    @Override
    public void render() {
        System.out.println("rendi 1%!");
    }
}