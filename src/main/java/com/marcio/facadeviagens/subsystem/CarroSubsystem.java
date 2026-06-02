package com.marcio.facadeviagens.subsystem;

import com.marcio.facadeviagens.model.ReservaCarro;
import com.marcio.facadeviagens.model.TipoCarro;

public class CarroSubsystem {
    public ReservaCarro reservarCarro(TipoCarro tipoCarro, int diarias) {
        if (diarias <= 0) {
            throw new IllegalArgumentException("As diarias do carro devem ser maiores que zero.");
        }

        double valor = tipoCarro.getValorDiaria() * diarias;

        return new ReservaCarro(tipoCarro, diarias, valor);
    }
}
