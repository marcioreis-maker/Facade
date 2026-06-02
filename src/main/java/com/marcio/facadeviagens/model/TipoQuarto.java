package com.marcio.facadeviagens.model;

public enum TipoQuarto {
    SIMPLES(1, "Quarto Simples", 200.00),
    EXECUTIVO(2, "Quarto Executivo", 200.00 * 1.5),
    SUITE_PRESIDENCIAL(3, "Suite Presidencial", 200.00 * 1.5 * 3.0);

    private final int opcao;
    private final String descricao;
    private final double valorPessoaDiaria;

    TipoQuarto(int opcao, String descricao, double valorPessoaDiaria) {
        this.opcao = opcao;
        this.descricao = descricao;
        this.valorPessoaDiaria = valorPessoaDiaria;
    }

    public static TipoQuarto porOpcao(int opcao) {
        for (TipoQuarto tipo : values()) {
            if (tipo.opcao == opcao) {
                return tipo;
            }
        }

        throw new IllegalArgumentException("Tipo de quarto invalido.");
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValorPessoaDiaria() {
        return valorPessoaDiaria;
    }
}
