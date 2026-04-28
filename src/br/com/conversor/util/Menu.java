package br.com.conversor.util;

import br.com.conversor.modelo.Moeda;

import java.util.Scanner;

public class Menu {

    public static void exibirMenu() {
        System.out.println("=====================================");
        System.out.println("     CONVERSOR DE MOEDAS - JAVA      ");
        System.out.println("=====================================");
        System.out.println("1 - Converter moeda");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    public static int lerOpcao(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Opcao invalida. Digite um numero: ");
            scanner.next();
        }
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    public static Moeda escolherMoeda(Scanner scanner, String titulo) {
        System.out.println();
        System.out.println(titulo);

        Moeda[] moedas = Moeda.values();
        for (int i = 0; i < moedas.length; i++) {
            System.out.println((i + 1) + " - " + moedas[i]);
        }

        int indice;
        while (true) {
            System.out.print("Digite o numero da moeda: ");
            if (scanner.hasNextInt()) {
                indice = scanner.nextInt();
                scanner.nextLine();
                if (indice >= 1 && indice <= moedas.length) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("Opcao invalida. Tente novamente.");
        }

        return moedas[indice - 1];
    }
}
