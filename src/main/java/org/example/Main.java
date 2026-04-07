package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n ----- MENU ESTACIONAMENTO -----");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saída");
            System.out.println("3 - Exibir vagas livres");
            System.out.println("4 - Sair");
            System.out.println("Escolha sua opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();
            System.out.println(" Usuário digitou a opção: " + opcao);
        } while (opcao != 4);
        System.out.println("Usuário saiu do sistema");

    }
}
