package com.marcio.facadeviagens.subsystem;

import com.marcio.facadeviagens.model.FormaPagamento;
import com.marcio.facadeviagens.model.ResultadoPagamento;

public class PagamentoSubsystem {
    public ResultadoPagamento calcularPagamento(double valorBase, FormaPagamento formaPagamento, int parcelasCredito) {
        return switch (formaPagamento) {
            case PIX -> aplicarDesconto(valorBase, formaPagamento, 1, 0.10);
            case BOLETO -> aplicarDesconto(valorBase, formaPagamento, 1, 0.05);
            case DEBITO -> new ResultadoPagamento(formaPagamento, 1, valorBase, 0.00, valorBase);
            case CREDITO -> calcularCredito(valorBase, parcelasCredito);
        };
    }

    private ResultadoPagamento aplicarDesconto(double valorBase, FormaPagamento formaPagamento, int parcelas, double percentual) {
        double desconto = valorBase * percentual;
        double valorFinal = valorBase - desconto;

        return new ResultadoPagamento(formaPagamento, parcelas, valorBase, -desconto, valorFinal);
    }

    private ResultadoPagamento calcularCredito(double valorBase, int parcelas) {
        if (parcelas < 1 || parcelas > 6) {
            throw new IllegalArgumentException("O credito pode ser parcelado de 1 a 6 vezes.");
        }

        double percentualJuros = Math.max(0, parcelas - 1) * 0.0399;
        double acrescimo = valorBase * percentualJuros;
        double valorFinal = valorBase + acrescimo;

        return new ResultadoPagamento(FormaPagamento.CREDITO, parcelas, valorBase, acrescimo, valorFinal);
    }
}
