package com.banco.bancojava.controller;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import com.banco.bancojava.model.Cliente;
public class ClienteController {
    @FXML private TextField txtNome;
    @FXML private TextField txtCpf;
    @FXML private TextField txtEmail;
    @FXML private TextField txtTelefone;
    @FXML private Label lblMensagem;
    @FXML
    public void cadastrarCliente() {
        String nome = txtNome.getText();String cpf = txtCpf.getText();
        String email = txtEmail.getText();
        String telefone = txtTelefone.getText();
        if (nome != null && !nome.isEmpty() && cpf != null && !cpf.isEmpty()
                && email != null && !email.isEmpty() && telefone != null && !telefone.isEmpty()) {
            Cliente novoCliente = new Cliente(nome, cpf, email, telefone);
            lblMensagem.setText("Cliente " + novoCliente.getNome() + " adicionado(a) com sucesso!");
            System.out.println("\n[SISTEMA GUI] Novo cliente registrado: " + novoCliente.getNome());
            txtNome.clear();
            txtCpf.clear();
            txtEmail.clear();
            txtTelefone.clear();
        } else {
            lblMensagem.setText("Erro: Preencha todos os campos.");
        }
    }
}