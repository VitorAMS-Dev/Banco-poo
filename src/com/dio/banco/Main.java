package com.dio.banco;

import com.dio.banco.exception.SaldoInsuficienteException;
import com.dio.banco.exception.ValorInvalidoException;
import com.dio.banco.model.Banco;
import com.dio.banco.model.Cliente;
import com.dio.banco.model.Conta;
import com.dio.banco.model.ContaCorrente;
import com.dio.banco.model.ContaPoupanca;

public class Main {

    public static void main(String[] args) {
        Banco banco = new Banco("Banco Digital DIO");

        System.out.println("=== Demonstração do Banco Digital com Java e POO ===\n");

        Cliente joao = new Cliente("João Silva", "111.111.111-11");
        Cliente maria = new Cliente("Maria Souza", "222.222.222-22");

        ContaCorrente contaJoao = new ContaCorrente("0001", joao, 500.0);
        ContaPoupanca contaMaria = new ContaPoupanca("0001", maria, 0.005);

        banco.registrarConta(contaJoao);
        banco.registrarConta(contaMaria);

        System.out.println("\n--- Operações ---");
        contaJoao.depositar(1000.0);
        contaMaria.depositar(2000.0);

        // Polimorfismo: cada conta sabe sacar com sua própria regra
        contaJoao.sacar(1300.0); // usa o limite do cheque especial
        contaMaria.sacar(500.0);

        contaJoao.transferir(50.0, contaMaria);

        System.out.println("\n--- Rendimento da poupança ---");
        contaMaria.aplicarRendimento();

        System.out.println("\n--- Extratos ---");
        contaJoao.exibirExtrato();
        contaMaria.exibirExtrato();

        System.out.println("\n--- Visão geral do banco (polimorfismo) ---");
        banco.exibirTodasAsContas();

        System.out.println("\n--- Tratamento de exceções ---");
        try {
            contaMaria.sacar(99999.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        try {
            contaJoao.depositar(-10.0);
        } catch (ValorInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        System.out.println("\n--- Busca de conta pelo número ---");
        banco.buscarContaPorNumero(contaJoao.getNumero())
            .ifPresent(Conta::exibirExtrato);
    }
}
