package com.marcio.facadeviagens.model;

public enum ClasseVoo {
    PRIMEIRA_CLASSE("1a Classe"),
    EXECUTIVA("Classe Executiva"),
    ECONOMICA("Classe Economica");

    private final String descricao;

    ClasseVoo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
