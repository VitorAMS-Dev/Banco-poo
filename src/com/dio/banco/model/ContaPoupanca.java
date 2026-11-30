package com.dio.banco.model;

import com.dio.banco.enums.TipoTransacao;

public class ContaPoupanca extends Conta {

    private final double taxaRendimentoMensal;

    public ContaPoupanca(String agencia, Cliente titular, double taxaRendimentoMensal) {
        super(agencia, titular);
        this.taxaRendimentoMensal = taxaRendimentoMensal;
    }

    @Override
    public void sacar(double valor) {
        validarValorPositivo(valor);
        validarSaldoDisponivel(valor);
        debitarSaldo(valor);
        registrar(TipoTransacao.SAQUE, valor);
        System.out.printf("Saque de R$ %.2f realizado na conta poupança %d. Novo saldo: R$ %.2f%n",
            valor, getNumero(), getSaldo());
    }

    public void aplicarRendimento() {
        double rendimento = getSaldo() * taxaRendimentoMensal;
        if (rendimento > 0) {
            depositarRendimento(rendimento);
        }
    }

    private void depositarRendimento(double rendimento) {
        // Usa o método protegido para registrar sem passar pela validação de depósito comum,
        // já que rendimento não é um "depósito" feito pelo cliente.
        debitarSaldo(-rendimento);
        registrar(TipoTransacao.RENDIMENTO, rendimento);
        System.out.printf("Rendimento de R$ %.2f aplicado na conta poupança %d. Novo saldo: R$ %.2f%n",
            rendimento, getNumero(), getSaldo());
    }

    public double getTaxaRendimentoMensal() {
        return taxaRendimentoMensal;
    }
}
