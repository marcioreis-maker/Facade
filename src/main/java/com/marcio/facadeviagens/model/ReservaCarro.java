package com.marcio.facadeviagens.model;

public class ReservaCarro {
    private final TipoCarro tipoCarro;
    private final int diarias;
    private final double valor;

    public ReservaCarro(TipoCarro tipoCarro, int diarias, double valor) {
        this.tipoCarro = tipoCarro;
        this.diarias = diarias;
        this.valor = valor;
    }

    public TipoCarro getTipoCarro() {
        return tipoCarro;
    }

    public int getDiarias() {
        return diarias;
    }

    public double getValor() {
        return valor;
    }
}
