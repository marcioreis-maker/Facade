package com.marcio.facadeviagens;

import com.marcio.facadeviagens.facade.CompraPacoteFacade;
import com.marcio.facadeviagens.model.ClasseVoo;
import com.marcio.facadeviagens.model.CompraPacoteRequest;
import com.marcio.facadeviagens.model.Comprador;
import com.marcio.facadeviagens.model.FormaPagamento;
import com.marcio.facadeviagens.model.PacoteViagem;
import com.marcio.facadeviagens.model.PosicaoAssento;
import com.marcio.facadeviagens.model.ReservaVoo;
import com.marcio.facadeviagens.model.ResultadoPagamento;
import com.marcio.facadeviagens.model.TipoCarro;
import com.marcio.facadeviagens.model.TipoQuarto;
import com.marcio.facadeviagens.subsystem.PagamentoSubsystem;
import com.marcio.facadeviagens.subsystem.VooSubsystem;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FacadeViagensApplicationTests {
    @Test
    void deveReservarAssentoEconomico() {
        VooSubsystem vooSubsystem = new VooSubsystem();

        ReservaVoo reserva = vooSubsystem.reservarPassagem("12F");

        assertEquals("12F", reserva.getAssento());
        assertEquals(ClasseVoo.ECONOMICA, reserva.getClasseVoo());
        assertEquals("lado direito", reserva.getLadoAeronave());
        assertEquals(PosicaoAssento.JANELA, reserva.getPosicaoAssento());
        assertEquals(500.00, reserva.getValor(), 0.01);
    }

    @Test
    void deveCalcularJurosDoCreditoAPartirDaSegundaParcela() {
        PagamentoSubsystem pagamentoSubsystem = new PagamentoSubsystem();

        ResultadoPagamento pagamento = pagamentoSubsystem.calcularPagamento(1000.00, FormaPagamento.CREDITO, 3);

        assertEquals(79.80, pagamento.getAjuste(), 0.01);
        assertEquals(1079.80, pagamento.getValorFinal(), 0.01);
    }

    @Test
    void deveAplicarDescontoNoPix() {
        PagamentoSubsystem pagamentoSubsystem = new PagamentoSubsystem();

        ResultadoPagamento pagamento = pagamentoSubsystem.calcularPagamento(1000.00, FormaPagamento.PIX, 1);

        assertEquals(-100.00, pagamento.getAjuste(), 0.01);
        assertEquals(900.00, pagamento.getValorFinal(), 0.01);
    }

    @Test
    void deveComprarPacotePelaFacade() {
        CompraPacoteFacade facade = new CompraPacoteFacade();
        CompraPacoteRequest request = new CompraPacoteRequest(
                List.of(
                        new Comprador("Marcio", "111.111.111-11"),
                        new Comprador("Ana", "222.222.222-22")
                ),
                "4C",
                TipoQuarto.EXECUTIVO,
                2,
                TipoCarro.EXECUTIVO,
                3,
                FormaPagamento.BOLETO,
                1
        );

        PacoteViagem pacote = facade.comprarPacote(request);

        assertEquals(2, pacote.getCompradores().size());
        assertEquals(ClasseVoo.EXECUTIVA, pacote.getReservaVoo().getClasseVoo());
        assertEquals(3850.00, pacote.getValorPacote(), 0.01);
        assertEquals(-192.50, pacote.getResultadoPagamento().getAjuste(), 0.01);
        assertEquals(3657.50, pacote.getResultadoPagamento().getValorFinal(), 0.01);
    }

    @Test
    void deveRejeitarAssentoForaDoAviao() {
        VooSubsystem vooSubsystem = new VooSubsystem();

        assertThrows(IllegalArgumentException.class, () -> vooSubsystem.reservarPassagem("33A"));
    }
}
