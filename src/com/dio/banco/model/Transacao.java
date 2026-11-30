package com.dio.banco.model;

import com.dio.banco.enums.TipoTransacao;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {

    private static final DateTimeFormatter FORMATO_DATA =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final TipoTransacao tipo;
    private final double valor;
    private final double saldoApos;
    private final LocalDateTime dataHora;

    public Transacao(TipoTransacao tipo, double valor, double saldoApos) {
        this.tipo = tipo;
        this.valor = valor;
        this.saldoApos = saldoApos;
        this.dataHora = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return String.format(
            "[%s] %-25s R$ %10.2f | Saldo após: R$ %.2f",
            dataHora.format(FORMATO_DATA), tipo, valor, saldoApos);
    }
}
