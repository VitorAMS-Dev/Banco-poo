package com.dio.banco.exception;

public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(double saldoAtual, double valorSolicitado) {
        super(String.format(
            "Saldo insuficiente. Saldo atual: R$ %.2f | Valor solicitado: R$ %.2f",
            saldoAtual, valorSolicitado));
    }
}
