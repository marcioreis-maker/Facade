package com.marcio.facadeviagens.model;

public class ReservaVoo {
    private final String assento;
    private final ClasseVoo classeVoo;
    private final String ladoAeronave;
    private final PosicaoAssento posicaoAssento;
    private final double valor;

    public ReservaVoo(String assento, ClasseVoo classeVoo, String ladoAeronave, PosicaoAssento posicaoAssento, double valor) {
        this.assento = assento;
        this.classeVoo = classeVoo;
        this.ladoAeronave = ladoAeronave;
        this.posicaoAssento = posicaoAssento;
        this.valor = valor;
    }

    public String getAssento() {
        return assento;
    }

    public ClasseVoo getClasseVoo() {
        return classeVoo;
    }

    public String getLadoAeronave() {
        return ladoAeronave;
    }

    public PosicaoAssento getPosicaoAssento() {
        return posicaoAssento;
    }

    public double getValor() {
        return valor;
    }
}
