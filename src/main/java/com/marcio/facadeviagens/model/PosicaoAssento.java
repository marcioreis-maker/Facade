package com.marcio.facadeviagens.model;

public enum PosicaoAssento {
    JANELA("janela"),
    MEIO("meio"),
    CORREDOR("corredor");

    private final String descricao;

    PosicaoAssento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
