package com.marcio.facadeviagens.model;

public enum TipoCarro {
    ECONOMICO(1, "Carro Economico", 150.00),
    EXECUTIVO(2, "Carro Executivo", 150.00 * 2.0),
    LUXO(3, "Carro de Luxo", 150.00 * 2.0 * 2.0);

    private final int opcao;
    private final String descricao;
    private final double valorDiaria;

    TipoCarro(int opcao, String descricao, double valorDiaria) {
        this.opcao = opcao;
        this.descricao = descricao;
        this.valorDiaria = valorDiaria;
    }

    public static TipoCarro porOpcao(int opcao) {
        for (TipoCarro tipo : values()) {
            if (tipo.opcao == opcao) {
                return tipo;
            }
        }

        throw new IllegalArgumentException("Tipo de carro invalido.");
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }
}
