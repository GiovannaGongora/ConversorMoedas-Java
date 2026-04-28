package br.com.conversor;

import br.com.conversor.modelo.Moeda;
import br.com.conversor.servico.ConversorService;
import br.com.conversor.util.Menu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConversorService conversor = new ConversorService();

        boolean executando = true;

        while (executando) {
            Menu.exibirMenu();
            int opcao = Menu.lerOpcao(scanner);

            if (opcao == 0) {
                executando = false;
                System.out.println("Encerrando o conversor. Ate logo!");
                continue;
            }

            Moeda moedaOrigem = Menu.escolherMoeda(scanner, "Escolha a moeda de ORIGEM:");
            Moeda moedaDestino = Menu.escolherMoeda(scanner, "Escolha a moeda de DESTINO:");

            System.out.print("Digite o valor a ser convertido: ");
            double valor = lerValor(scanner);

            try {
                double resultado = conversor.converter(valor, moedaOrigem, moedaDestino);
                System.out.printf(
                        "%n>> %.2f %s equivale a %.2f %s%n%n",
                        valor, moedaOrigem.getCodigo(),
                        resultado, moedaDestino.getCodigo()
                );
            } catch (IllegalArgumentException e) {
                System.out.println("Erro na conversao: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static double lerValor(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Valor invalido. Digite um numero: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }
}
