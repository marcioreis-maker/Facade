package com.marcio.facadeviagens.model;

public enum FormaPagamento {
    PIX(1, "Pix"),
    BOLETO(2, "Boleto"),
    DEBITO(3, "Debito"),
    CREDITO(4, "Credito");

    private final int opcao;
    private final String descricao;

    FormaPagamento(int opcao, String descricao) {
        this.opcao = opcao;
        this.descricao = descricao;
    }

    public static FormaPagamento porOpcao(int opcao) {
        for (FormaPagamento forma : values()) {
            if (forma.opcao == opcao) {
                return forma;
            }
        }

        throw new IllegalArgumentException("Forma de pagamento invalida.");
    }

    public String getDescricao() {
        return descricao;
    }
}
