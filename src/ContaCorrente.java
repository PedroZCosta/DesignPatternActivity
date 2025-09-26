public class ContaCorrente extends ContaAbstrata{
    private double limChequeEspecial;

    public ContaCorrente() {
    }

    public ContaCorrente(double limChequeEspecial) {
        this.limChequeEspecial = limChequeEspecial;
    }

    public ContaCorrente(String numeroConta, double saldoInicial, Cliente c) {
        super();
    }

    @Override
    public double obterLimite() {
        return getSaldo() + limChequeEspecial; // retorna como limite da conta a soma do saldo atual com o limite do cheque especial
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

    public double getLimChequeEspecial() {
        return limChequeEspecial;
    }

    public void setLimChequeEspecial(double limChequeEspecial) {
        this.limChequeEspecial = limChequeEspecial;
    }
}
