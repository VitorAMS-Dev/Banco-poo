package com.dio.banco.model;

import com.dio.banco.enums.TipoTransacao;
import com.dio.banco.exception.SaldoInsuficienteException;
import com.dio.banco.exception.ValorInvalidoException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata que define o comportamento e os atributos
 * comuns a qualquer tipo de conta bancária.
 */
public abstract class Conta {

    private static int proximoNumero = 1000;

    private final int numero;
    private final String agencia;
    private final Cliente titular;
    private final List<Transacao> historico;
    private double saldo;

    protected Conta(String agencia, Cliente titular) {
        this.numero = proximoNumero++;
        this.agencia = agencia;
        this.titular = titular;
        this.historico = new ArrayList<>();
        this.saldo = 0.0;
        titular.adicionarConta(this);
    }

    public void depositar(double valor) {
        validarValorPositivo(valor);
        this.saldo += valor;
        registrar(TipoTransacao.DEPOSITO, valor);
        System.out.printf("Depósito de R$ %.2f realizado na conta %d. Novo saldo: R$ %.2f%n",
            valor, numero, saldo);
    }

    /**
     * Cada tipo de conta pode ter regras diferentes de saque
     * (ex.: conta corrente com cheque especial), por isso o
     * método é abstrato e implementado pelas subclasses.
     */
    public abstract void sacar(double valor);

    public void transferir(double valor, Conta contaDestino) {
        validarValorPositivo(valor);
        this.sacar(valor);
        contaDestino.receberTransferencia(valor);
        System.out.printf("Transferência de R$ %.2f da conta %d para a conta %d realizada com sucesso.%n",
            valor, this.numero, contaDestino.numero);
    }

    protected void receberTransferencia(double valor) {
        this.saldo += valor;
        registrar(TipoTransacao.TRANSFERENCIA_RECEBIDA, valor);
    }

    public void exibirExtrato() {
        System.out.println("===== Extrato - Conta " + numero + " (" + titular.getNome() + ") =====");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma transação realizada.");
        } else {
            historico.forEach(System.out::println);
        }
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
        System.out.println("==============================================");
    }

    protected void validarValorPositivo(double valor) {
        if (valor <= 0) {
            throw new ValorInvalidoException("O valor da operação deve ser maior que zero.");
        }
    }

    protected void validarSaldoDisponivel(double valor) {
        if (valor > saldo) {
            throw new SaldoInsuficienteException(saldo, valor);
        }
    }

    protected void registrar(TipoTransacao tipo, double valor) {
        historico.add(new Transacao(tipo, valor, saldo));
    }

    protected void debitarSaldo(double valor) {
        this.saldo -= valor;
    }

    public int getNumero() {
        return numero;
    }

    public String getAgencia() {
        return agencia;
    }

    public Cliente getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTipoConta() {
        return this.getClass().getSimpleName();
    }
}
