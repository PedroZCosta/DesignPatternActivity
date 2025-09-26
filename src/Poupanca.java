public class Poupanca extends ContaAbstrata {

    public Poupanca() {
    }

    public Poupanca(String numeroConta, double saldoInicial, Cliente c) {
        super();
    }


    @Override
    public double obterLimite() {
        return getSaldo(); // retorna como limite da conta valor de seu saldo atual
    }

    @Override
    public void depositar(double valor) {
        setSaldo(getSaldo() + valor); // adiciona o valor ao saldo
        System.out.println("\nValor depositado!");
        System.out.printf("Agora seu saldo é de: R$" + getSaldo() + "\n");
    }

    @Override
    public void sacar(double valor) {
        setSaldo(getSaldo() - valor); // diminui valor do saldo
        System.out.println("\nValor sacado!");
        System.out.printf("Agora seu saldo é de: R$" + getSaldo() + "\n");

    }


}
