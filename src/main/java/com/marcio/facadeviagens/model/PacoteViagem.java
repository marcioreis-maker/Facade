package com.marcio.facadeviagens.model;

import java.util.List;

public class PacoteViagem {
    private final List<Comprador> compradores;
    private final ReservaVoo reservaVoo;
    private final ReservaHotel reservaHotel;
    private final ReservaCarro reservaCarro;
    private final double valorPacote;
    private final ResultadoPagamento resultadoPagamento;

    public PacoteViagem(
            List<Comprador> compradores,
            ReservaVoo reservaVoo,
            ReservaHotel reservaHotel,
            ReservaCarro reservaCarro,
            double valorPacote,
            ResultadoPagamento resultadoPagamento
    ) {
        this.compradores = List.copyOf(compradores);
        this.reservaVoo = reservaVoo;
        this.reservaHotel = reservaHotel;
        this.reservaCarro = reservaCarro;
        this.valorPacote = valorPacote;
        this.resultadoPagamento = resultadoPagamento;
    }

    public List<Comprador> getCompradores() {
        return compradores;
    }

    public ReservaVoo getReservaVoo() {
        return reservaVoo;
    }

    public ReservaHotel getReservaHotel() {
        return reservaHotel;
    }

    public ReservaCarro getReservaCarro() {
        return reservaCarro;
    }

    public double getValorPacote() {
        return valorPacote;
    }

    public ResultadoPagamento getResultadoPagamento() {
        return resultadoPagamento;
    }
}
