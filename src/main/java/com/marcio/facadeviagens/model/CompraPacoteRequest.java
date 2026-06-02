package com.marcio.facadeviagens.model;

import java.util.List;

public class CompraPacoteRequest {
    private final List<Comprador> compradores;
    private final String assento;
    private final TipoQuarto tipoQuarto;
    private final int diariasHotel;
    private final TipoCarro tipoCarro;
    private final int diariasCarro;
    private final FormaPagamento formaPagamento;
    private final int parcelasCredito;

    public CompraPacoteRequest(
            List<Comprador> compradores,
            String assento,
            TipoQuarto tipoQuarto,
            int diariasHotel,
            TipoCarro tipoCarro,
            int diariasCarro,
            FormaPagamento formaPagamento,
            int parcelasCredito
    ) {
        this.compradores = List.copyOf(compradores);
        this.assento = assento;
        this.tipoQuarto = tipoQuarto;
        this.diariasHotel = diariasHotel;
        this.tipoCarro = tipoCarro;
        this.diariasCarro = diariasCarro;
        this.formaPagamento = formaPagamento;
        this.parcelasCredito = parcelasCredito;
    }

    public List<Comprador> getCompradores() {
        return compradores;
    }

    public String getAssento() {
        return assento;
    }

    public TipoQuarto getTipoQuarto() {
        return tipoQuarto;
    }

    public int getDiariasHotel() {
        return diariasHotel;
    }

    public TipoCarro getTipoCarro() {
        return tipoCarro;
    }

    public int getDiariasCarro() {
        return diariasCarro;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public int getParcelasCredito() {
        return parcelasCredito;
    }
}
