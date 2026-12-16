public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public ContaBancaria(String titular, int numeroConta, double saldoInicial) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = (saldoInicial >= 0) ? saldoInicial : 0.0;
    }

    public String getTitular() {
        return titular;
    }

    public int getNumeroConta() {
        return numeroConta
    

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado: R$ " + valor);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado: R$ " + valor);
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Ana Beatriz", 15207418, 10000.00);
        conta.depositar(1000.00);
        conta.sacar(2000.00);
        System.out.println("Titular: " + conta.getTitular() + " | Conta: " + conta.getNumeroConta());
        System.out.println("Saldo final: R$ " + conta.getSaldo());
    }
}