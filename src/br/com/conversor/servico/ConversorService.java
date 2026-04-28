package br.com.conversor.servico;

import br.com.conversor.modelo.Moeda;

public class ConversorService {

    public double converter(double valor, Moeda origem, Moeda destino) {
        if (valor < 0) {
            throw new IllegalArgumentException("O valor nao pode ser negativo.");
        }
        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Moeda de origem ou destino invalida.");
        }

        double valorEmReais = valor * origem.getValorEmReais();

        return valorEmReais / destino.getValorEmReais();
    }
}
