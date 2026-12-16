# 🏦 Sistema de Gestão Bancária 

> Projeto prático desenvolvido em Java para aplicação dos fundamentos de **Programação Orientada a Objetos (POO)**, com foco em encapsulamento, integridade de dados e regras de negócio bancárias.

---

## 📋 Sobre o Projeto

Este projeto consiste na implementação de uma classe `ContaBancaria` desenvolvida para a disciplina de **Programação Orientada a Objetos** do bacharelado em **Engenharia de Software** (UniCesumar).

O sistema simula operações financeiras essenciais via console, garantindo que o estado interno da conta (titular, número e saldo) seja protegido contra alterações diretas e inconsistências, como saldos negativos ou transações inválidas.

---

## 🧠 Conceitos de POO Aplicados

- **Encapsulamento e Segurança:** Atributos sensíveis (`titular`, `numeroConta` e `saldo`) declarados com modificador de acesso `private`, restringindo o acesso direto externo.
- **Construtor com Validação:** Inicialização segura do objeto `ContaBancaria`, garantindo que saldos iniciais negativos sejam automaticamente tratados e definidos como `0.0`.
- **Métodos de Acesso Controlado (*Getters*):** Disponibilização de leitura segura dos dados através de `getTitular()`, `getNumeroConta()` e `getSaldo()`.
- **Regras de Negócio e Integridade:**
  - `depositar(double valor)`: Aceita apenas valores positivos (`valor > 0`), exibindo feedback no console.
  - `sacar(double valor)`: Valida se o valor solicitado é positivo e se há saldo suficiente disponível (`valor > 0 && valor <= saldo`) antes de efetuar a operação.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java (JDK 25)
- **Editor / IDE:** VS Code
- **Controle de Versão:** Git & GitHub

---

## 📂 Estrutura do Projeto

```text
├── ContaBancaria.java   # Classe principal contendo atributos, construtor, regras de negócio e método main
└── README.md            # Documentação do projeto
