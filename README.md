# Sistema Bancário em Java

Projeto desenvolvido com o objetivo de aplicar conceitos fundamentais de Programação Orientada a Objetos (POO) utilizando Java.

A aplicação simula operações básicas de uma conta bancária, utilizando conceitos como criação de objetos, construtores, encapsulamento e organização de responsabilidades entre classes.

## Funcionamento atual

O sistema é executado via terminal e permite realizar operações utilizando instâncias da classe `ContaBancaria`.

Atualmente, a aplicação é inicializada pela classe principal (`App.java`), com operações definidas para demonstrar o funcionamento da conta.

Como evolução futura, o projeto pretende receber entradas do usuário pelo terminal, permitindo criação de contas e movimentações de forma interativa.

## Tecnologias utilizadas

- Java JDK 17+

## Conceitos praticados

- Programação Orientada a Objetos (POO)
- Classes e objetos
- Construtores
- Encapsulamento
- Métodos
- Organização de código

## Pré-requisitos

- Java JDK 17 ou superior instalado

## Como executar

Compile os arquivos:

```bash
javac App.java ContaBancaria.java
```
Execute: 
```bash
java App
```
## Exemplo de Saída:
Conta aberta com sucesso!

Titular: Giovanna
Saldo: 0.00
Estado da conta: Conta Aberta.

Depósito realizado com sucesso!
Titular: Giovanna
Saldo: 100.00

Saque realizado com sucesso!
Titular: Giovanna
Saldo: 90.00

Conta encerrada.
Titular: Giovanna
Saldo: 90.00
Estado da conta: Conta fechada.
