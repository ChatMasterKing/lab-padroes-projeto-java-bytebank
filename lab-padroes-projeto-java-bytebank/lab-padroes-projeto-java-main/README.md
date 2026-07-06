# Explorando Padroes de Projeto na Pratica com Java

Projeto criado a partir do laboratorio da Digital Innovation One para consolidar, na pratica, alguns padroes de projeto usando Java puro.

O repositorio original explora os padroes:

- Singleton
- Strategy
- Facade

Nesta evolucao, foi adicionada uma simulacao simples de um banco digital, chamada **ByteBank Patterns**, aplicando os conceitos em um contexto mais proximo de regras de negocio.

## Padroes aplicados

### Singleton

Usado na classe `ConfiguracaoBanco`, responsavel por centralizar uma configuracao unica do sistema: o limite diario de saque.

### Strategy

Usado nas politicas de tarifa bancaria:

- `TarifaContaCorrente`
- `TarifaContaPremium`
- `TarifaInvestimento`

Cada tipo de conta possui uma regra diferente de tarifa, e a conta pode trocar a estrategia utilizada sem alterar a classe principal.

### Chain of Responsibility

Usado na cadeia de validacao de saque:

- `ValidadorValorPositivo`
- `ValidadorSaldoDisponivel`
- `ValidadorLimiteDiario`

Cada validador possui uma responsabilidade especifica. Se uma regra falhar, a operacao e interrompida e uma mensagem de erro e retornada.

### Facade

Usado na classe `BancoFacade`, que simplifica a execucao da operacao de saque. Ela esconde a complexidade de validar saldo, aplicar tarifa, verificar limite diario e debitar o valor da conta.

## Estrutura adicionada

```text
src/one/digitalinnovation/gof/banco
├── chain
│   ├── ValidadorSaque.java
│   ├── ValidadorValorPositivo.java
│   ├── ValidadorSaldoDisponivel.java
│   └── ValidadorLimiteDiario.java
├── facade
│   └── BancoFacade.java
├── model
│   ├── ContaBancaria.java
│   └── ResultadoOperacao.java
├── singleton
│   └── ConfiguracaoBanco.java
└── strategy
    ├── PoliticaTarifa.java
    ├── TarifaContaCorrente.java
    ├── TarifaContaPremium.java
    └── TarifaInvestimento.java
```

## Como executar

Compile o projeto:

```bash
javac -encoding ISO-8859-1 -d bin $(find src -name "*.java")
```

Execute a classe principal:

```bash
java -cp bin one.digitalinnovation.gof.Test
```

No Windows PowerShell, se o comando `find` nao funcionar, compile pela IDE, como IntelliJ, Eclipse ou VS Code com Extension Pack for Java.

## Exemplo de saida da evolucao

```text
--- ByteBank Patterns ---
Saque aprovado. Valor: R$ 100, tarifa: R$ 2, saldo final: R$ 498
Saldo insuficiente para saque + tarifa
Saque aprovado. Valor: R$ 200, tarifa: R$ 0, saldo final: R$ 298
```

## Objetivo do projeto

Demonstrar, de forma simples e pratica, como padroes de projeto ajudam a organizar regras de negocio, reduzir acoplamento e facilitar manutencao do codigo.

A proposta foi evoluir o laboratorio original com uma camada de dominio bancario, conectando os padroes a um problema comum: validacao e processamento de saques.
