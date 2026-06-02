package com.marcio.facadeviagens.facade;

import com.marcio.facadeviagens.model.CompraPacoteRequest;
import com.marcio.facadeviagens.model.PacoteViagem;
import com.marcio.facadeviagens.model.ReservaCarro;
import com.marcio.facadeviagens.model.ReservaHotel;
import com.marcio.facadeviagens.model.ReservaVoo;
import com.marcio.facadeviagens.model.ResultadoPagamento;
import com.marcio.facadeviagens.subsystem.CarroSubsystem;
import com.marcio.facadeviagens.subsystem.HotelSubsystem;
import com.marcio.facadeviagens.subsystem.PagamentoSubsystem;
import com.marcio.facadeviagens.subsystem.VooSubsystem;

public class CompraPacoteFacade {
    private final VooSubsystem vooSubsystem;
    private final HotelSubsystem hotelSubsystem;
    private final CarroSubsystem carroSubsystem;
    private final PagamentoSubsystem pagamentoSubsystem;

    public CompraPacoteFacade() {
        this.vooSubsystem = new VooSubsystem();
        this.hotelSubsystem = new HotelSubsystem();
        this.carroSubsystem = new CarroSubsystem();
        this.pagamentoSubsystem = new PagamentoSubsystem();
    }

    public PacoteViagem comprarPacote(CompraPacoteRequest request) {
        validarRequest(request);

        // A Facade conhece a ordem das chamadas. O cliente nao precisa falar com os subsistemas.
        ReservaVoo reservaVoo = vooSubsystem.reservarPassagem(request.getAssento());
        ReservaHotel reservaHotel = hotelSubsystem.reservarQuarto(
                request.getTipoQuarto(),
                request.getCompradores().size(),
                request.getDiariasHotel()
        );
        ReservaCarro reservaCarro = carroSubsystem.reservarCarro(request.getTipoCarro(), request.getDiariasCarro());

        double valorPacote = reservaVoo.getValor() + reservaHotel.getValor() + reservaCarro.getValor();
        ResultadoPagamento resultadoPagamento = pagamentoSubsystem.calcularPagamento(
                valorPacote,
                request.getFormaPagamento(),
                request.getParcelasCredito()
        );

        return new PacoteViagem(
                request.getCompradores(),
                reservaVoo,
                reservaHotel,
                reservaCarro,
                valorPacote,
                resultadoPagamento
        );
    }

    private void validarRequest(CompraPacoteRequest request) {
        if (request.getCompradores().isEmpty()) {
            throw new IllegalArgumentException("Informe pelo menos um comprador.");
        }
    }
}
