package com.dio.banco.model;

import com.dio.banco.enums.TipoTransacao;
import com.dio.banco.exception.SaldoInsuficienteException;

public class ContaCorrente extends Conta {

    private final double limiteChequeEspecial;

    public ContaCorrente(String agencia, Cliente titular, double limiteChequeEspecial) {
        super(agencia, titular);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void sacar(double valor) {
        validarValorPositivo(valor);
        double saldoDisponivel = getSaldo() + limiteChequeEspecial;
        if (valor > saldoDisponivel) {
            throw new SaldoInsuficienteException(saldoDisponivel, valor);
        }
        debitarSaldo(valor);
        registrar(TipoTransacao.SAQUE, valor);
        System.out.printf("Saque de R$ %.2f realizado na conta corrente %d. Novo saldo: R$ %.2f%n",
            valor, getNumero(), getSaldo());
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }
}
