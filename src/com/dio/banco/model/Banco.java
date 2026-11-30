package com.dio.banco.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Representa a instituição bancária, responsável por
 * gerenciar o conjunto de contas e clientes cadastrados.
 */
public class Banco {

    private final String nome;
    private final List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void registrarConta(Conta conta) {
        contas.add(conta);
        System.out.printf("Conta %d (%s) registrada com sucesso para %s.%n",
            conta.getNumero(), conta.getTipoConta(), conta.getTitular().getNome());
    }

    public Optional<Conta> buscarContaPorNumero(int numero) {
        return contas.stream()
            .filter(c -> c.getNumero() == numero)
            .findFirst();
    }

    public void exibirTodasAsContas() {
        System.out.println("===== Contas do " + nome + " =====");
        for (Conta conta : contas) {
            System.out.printf("Conta %d | %s | Titular: %s | Saldo: R$ %.2f%n",
                conta.getNumero(), conta.getTipoConta(), conta.getTitular().getNome(), conta.getSaldo());
        }
        System.out.println("=================================");
    }

    public String getNome() {
        return nome;
    }

    public List<Conta> getContas() {
        return contas;
    }
}
