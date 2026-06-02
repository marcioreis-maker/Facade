package com.marcio.facadeviagens.model;

public class ReservaHotel {
    private final TipoQuarto tipoQuarto;
    private final int quantidadePessoas;
    private final int diarias;
    private final double valor;

    public ReservaHotel(TipoQuarto tipoQuarto, int quantidadePessoas, int diarias, double valor) {
        this.tipoQuarto = tipoQuarto;
        this.quantidadePessoas = quantidadePessoas;
        this.diarias = diarias;
        this.valor = valor;
    }

    public TipoQuarto getTipoQuarto() {
        return tipoQuarto;
    }

    public int getQuantidadePessoas() {
        return quantidadePessoas;
    }

    public int getDiarias() {
        return diarias;
    }

    public double getValor() {
        return valor;
    }
}
