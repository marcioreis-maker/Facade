package com.marcio.facadeviagens.subsystem;

import com.marcio.facadeviagens.model.ClasseVoo;
import com.marcio.facadeviagens.model.PosicaoAssento;
import com.marcio.facadeviagens.model.ReservaVoo;

public class VooSubsystem {
    private static final double VALOR_ECONOMICA = 500.00;

    public ReservaVoo reservarPassagem(String assentoInformado) {
        String assento = normalizarAssento(assentoInformado);
        int fileira = extrairFileira(assento);
        char poltrona = assento.charAt(assento.length() - 1);

        validarFileira(fileira);
        validarPoltrona(poltrona);

        ClasseVoo classeVoo = definirClasse(fileira);
        String ladoAeronave = definirLado(poltrona);
        PosicaoAssento posicaoAssento = definirPosicao(poltrona);
        double valor = calcularValor(classeVoo);

        return new ReservaVoo(assento, classeVoo, ladoAeronave, posicaoAssento, valor);
    }

    private String normalizarAssento(String assentoInformado) {
        if (assentoInformado == null || assentoInformado.isBlank()) {
            throw new IllegalArgumentException("Assento nao informado.");
        }

        return assentoInformado.trim().toUpperCase();
    }

    private int extrairFileira(String assento) {
        try {
            return Integer.parseInt(assento.substring(0, assento.length() - 1));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Formato de assento invalido. Use exemplos como 1A ou 12F.");
        }
    }

    private void validarFileira(int fileira) {
        if (fileira < 1 || fileira > 32) {
            throw new IllegalArgumentException("A fileira deve estar entre 1 e 32.");
        }
    }

    private void validarPoltrona(char poltrona) {
        if (poltrona < 'A' || poltrona > 'F') {
            throw new IllegalArgumentException("A poltrona deve ser A, B, C, D, E ou F.");
        }
    }

    private ClasseVoo definirClasse(int fileira) {
        if (fileira <= 3) {
            return ClasseVoo.PRIMEIRA_CLASSE;
        }

        if (fileira <= 8) {
            return ClasseVoo.EXECUTIVA;
        }

        return ClasseVoo.ECONOMICA;
    }

    private String definirLado(char poltrona) {
        if (poltrona == 'A' || poltrona == 'B' || poltrona == 'C') {
            return "lado esquerdo";
        }

        return "lado direito";
    }

    private PosicaoAssento definirPosicao(char poltrona) {
        if (poltrona == 'A' || poltrona == 'F') {
            return PosicaoAssento.JANELA;
        }

        if (poltrona == 'B' || poltrona == 'E') {
            return PosicaoAssento.MEIO;
        }

        return PosicaoAssento.CORREDOR;
    }

    private double calcularValor(ClasseVoo classeVoo) {
        double valorExecutiva = VALOR_ECONOMICA + (VALOR_ECONOMICA * 2.5);
        double valorPrimeiraClasse = valorExecutiva + (valorExecutiva * 1.5);

        return switch (classeVoo) {
            case ECONOMICA -> VALOR_ECONOMICA;
            case EXECUTIVA -> valorExecutiva;
            case PRIMEIRA_CLASSE -> valorPrimeiraClasse;
        };
    }
}
