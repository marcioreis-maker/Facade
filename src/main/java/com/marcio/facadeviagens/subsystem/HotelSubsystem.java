package com.marcio.facadeviagens.subsystem;

import com.marcio.facadeviagens.model.ReservaHotel;
import com.marcio.facadeviagens.model.TipoQuarto;

public class HotelSubsystem {
    public ReservaHotel reservarQuarto(TipoQuarto tipoQuarto, int quantidadePessoas, int diarias) {
        validarQuantidade("quantidade de pessoas", quantidadePessoas);
        validarQuantidade("diarias do hotel", diarias);

        double valor = tipoQuarto.getValorPessoaDiaria() * quantidadePessoas * diarias;

        return new ReservaHotel(tipoQuarto, quantidadePessoas, diarias, valor);
    }

    private void validarQuantidade(String campo, int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O campo " + campo + " deve ser maior que zero.");
        }
    }
}
