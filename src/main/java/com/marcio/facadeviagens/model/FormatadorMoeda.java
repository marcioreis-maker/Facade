package com.marcio.facadeviagens.model;

import java.text.NumberFormat;
import java.util.Locale;

public class FormatadorMoeda {
    private static final NumberFormat FORMATO = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    private FormatadorMoeda() {
    }

    public static String formatar(double valor) {
        return FORMATO.format(valor);
    }
}
