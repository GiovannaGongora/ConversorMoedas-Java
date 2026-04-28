package br.com.conversor.modelo;

public enum Moeda {

    REAL("BRL", "Real Brasileiro", 1.00),
    DOLAR("USD", "Dolar Americano", 5.10),
    EURO("EUR", "Euro", 5.55),
    LIBRA("GBP", "Libra Esterlina", 6.45),
    PESO_ARGENTINO("ARS", "Peso Argentino", 0.0055),
    IENE("JPY", "Iene Japones", 0.034);

    private final String codigo;
    private final String nome;
    private final double valorEmReais;

    Moeda(String codigo, String nome, double valorEmReais) {
        this.codigo = codigo;
        this.nome = nome;
        this.valorEmReais = valorEmReais;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getValorEmReais() {
        return valorEmReais;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}
