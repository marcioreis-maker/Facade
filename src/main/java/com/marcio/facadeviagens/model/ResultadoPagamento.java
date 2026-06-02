package com.marcio.facadeviagens.model;

public class ResultadoPagamento {
    private final FormaPagamento formaPagamento;
    private final int parcelas;
    private final double valorBase;
    private final double ajuste;
    private final double valorFinal;

    public ResultadoPagamento(FormaPagamento formaPagamento, int parcelas, double valorBase, double ajuste, double valorFinal) {
        this.formaPagamento = formaPagamento;
        this.parcelas = parcelas;
        this.valorBase = valorBase;
        this.ajuste = ajuste;
        this.valorFinal = valorFinal;
    }

    public String getDescricaoPagamento() {
        if (formaPagamento == FormaPagamento.CREDITO) {
            return formaPagamento.getDescricao() + " em " + parcelas + " parcela(s)";
        }

        return formaPagamento.getDescricao();
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public int getParcelas() {
        return parcelas;
    }

    public double getValorBase() {
        return valorBase;
    }

    public double getAjuste() {
        return ajuste;
    }

    public double getValorFinal() {
        return valorFinal;
    }
}
