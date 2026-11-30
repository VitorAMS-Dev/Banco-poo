# Criando um Banco Digital com Java e Orientação a Objetos

Projeto Java que simula as operações básicas de um banco digital, demonstrando
**abstração**, **herança**, **polimorfismo**, **encapsulamento** e **exceções customizadas**.

## Estrutura (modularizada por responsabilidade)

```
src/com/dio/banco/
├── Main.java                      # Ponto de entrada / demonstração
├── model/
│   ├── Cliente.java               # Titular das contas
│   ├── Conta.java                 # Classe abstrata: regras comuns (depósito, transferência, extrato)
│   ├── ContaCorrente.java         # Conta com limite de cheque especial
│   ├── ContaPoupanca.java         # Conta com rendimento mensal
│   ├── Transacao.java             # Registro de cada movimentação (histórico/extrato)
│   └── Banco.java                 # Agrega e gerencia o conjunto de contas
├── enums/
│   └── TipoTransacao.java         # DEPOSITO, SAQUE, TRANSFERENCIA_*, RENDIMENTO
└── exception/
    ├── SaldoInsuficienteException.java
    └── ValorInvalidoException.java
```

## Conceitos de POO aplicados

- **Abstração**: `Conta` é abstrata e define o fluxo comum (depositar, transferir, extrato),
  deixando `sacar()` como método abstrato — cada tipo de conta tem sua própria regra de saque.
- **Herança e Polimorfismo**: `ContaCorrente` (com cheque especial) e `ContaPoupanca` (com rendimento)
  herdam de `Conta` e sobrescrevem `sacar()`. O `Banco` trata todas como `Conta`, sem saber o tipo concreto.
- **Encapsulamento**: saldo e histórico são privados; só são alterados por métodos controlados
  que validam regras de negócio.
- **Exceções customizadas**: `SaldoInsuficienteException` e `ValorInvalidoException` deixam
  o tratamento de erros explícito e específico do domínio bancário.
- **Composição**: `Cliente` possui uma lista de `Conta`; `Conta` possui um histórico de `Transacao`;
  `Banco` agrega várias `Conta`.

## Como compilar e executar

```bash
cd src
javac com/dio/banco/**/*.java com/dio/banco/Main.java -d ../out
java -cp ../out com.dio.banco.Main
```

(ou, de forma simples, a partir da raiz do projeto: `javac -d out $(find src -name "*.java") && java -cp out com.dio.banco.Main`)

## Possíveis evoluções

- Persistência em banco de dados (JDBC/JPA) em vez de memória.
- Camada de serviço/repositório separada da camada de modelo.
- Testes unitários com JUnit para cada regra de negócio.
- Novo tipo de conta (ex.: `ContaInvestimento`) reaproveitando toda a estrutura existente.
