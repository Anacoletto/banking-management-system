# 🏦 Sistema de Gestão Bancária (`ContaBancaria`)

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
```

---

## 🚀 Como Executar o Projeto

1. Certifique-se de ter o **Java JDK** instalado em sua máquina.
2. Baixe o arquivo `ContaBancaria.java` deste repositório.
3. Abra o terminal na pasta onde o arquivo foi salvo e compile o código:
   ```bash
   javac ContaBancaria.java
   ```
4. Execute a aplicação:
   ```bash
   java ContaBancaria
   ```

---

## 💻 Exemplo de Saída no Console

Ao executar o método `main` com os cenários de teste configurados (saldo inicial de R$ 10.000,00, depósito de R$ 1.000,00 e saque de R$ 2.000,00), o terminal exibe:

```text
Depósito realizado: R$ 1000.0
Saque realizado: R$ 2000.0
Titular: Ana Beatriz | Conta: 15207418
Saldo final: R$ 9000.0
```

---

## 📚 Referências Teóricas

- DEITEL, P. J. *Java: como programar*. 8. ed. São Paulo: Pearson Prentice Hall, 2010.
- SCHILDT, H. *Programação com Java*. São Paulo: McGraw Hill Education, 2014.

---

## 👩‍💻 Autora

Desenvolvido por **Ana Beatriz Pereira Coletto**  
[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Anacoletto)
