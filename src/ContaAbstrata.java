public abstract class ContaAbstrata {
    private String numeroDaConta;
    private double saldo;
    private Cliente cliente;

    public abstract double obterLimite();

    public abstract void depositar(double valor);

    public abstract void sacar(double valor);

    public String getNumeroDaConta() {
        return numeroDaConta;
    }

    public void setNumeroDaConta(String numeroDaConta) {
        this.numeroDaConta = numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


}
