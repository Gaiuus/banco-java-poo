package com.banco.bancojava;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.banco.bancojava.model.*;
import java.io.IOException;
public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("cadastro.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 400);
        stage.setTitle("Banco Java - Cadastro");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
// =======================================================
// OBJETIVO PRINCIPAL: Testes lógicos de POO no Console
// =======================================================
        System.out.println("===== INICIANDO TESTES DA LOGICA POO =====");
        Cliente cliNormal = new Cliente("Carlos Souza", "111.222.333-44", "carlos@email.com",
                "9999-1111");
        Associado cliAssociado = new Associado("Ana Paula", "555.666.777-88", "ana@email.com",
                "9999-2222");
        ContaCorrente cc = new ContaCorrente(cliNormal, 200.0);
        ContaPoupanca cpAssinante = new ContaPoupanca(cliAssociado, 1000.0, true);
        ContaPoupanca cpNaoAssinante = new ContaPoupanca(cliNormal, 300.0, false);
        System.out.println("\n--- TESTE CONTA CORRENTE ---");
        cc.exibirInformacoes();

        cc.sacar(600.0); // Saldo 200 + Limite 500 = R$ 700 limite. Saque de R$ 600 deve ser bem-sucedido.

                cc.sacar(150.0); // Tentativa deve falhar devido ao limite estourado.
        System.out.println("\n--- TESTE CONTA POUPAN\u00c7A (ASSINANTE) ---");
        cpAssinante.exibirInformacoes();
        cpAssinante.sacar(100.0); // Sem taxa de saque.
        cpAssinante.cobrarTaxaMensal(); // Debita R$ 5,00 de mensalidade.
        System.out.println("\n--- TESTE CONTA POUPAN\u00c7A (NAO ASSINANTE) ---");
        cpNaoAssinante.exibirInformacoes();
        cpNaoAssinante.sacar(50.0); // Cobra taxa de R$ 5,00.
        System.out.println("\n--- TESTE DE IMPLEMENTACAO DA INTERFACE COFRINHO ---");
        cc.render();
        cpAssinante.render();

        cliAssociado.render();
        System.out.println("\n===== TESTES CONCLUIDOS. INICIANDO INTERFACE GRAFICA =====\n");
// =======================================================
// OBJETIVO SECUNDARIO: Inicialização da Interface
// =======================================================
        launch();
    }
}