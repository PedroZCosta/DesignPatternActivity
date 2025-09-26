public class BancoItau implements IBancoGeral{

    @Override
    public ContaAbstrata abrirConta(Cliente c, String numeroConta, double saldoInicial, String tipo) {
        ContaAbstrata conta = null;
        if (tipo.equalsIgnoreCase("Poupança")) {
            conta = new Poupanca(numeroConta, saldoInicial, c);
        } else if (tipo.equalsIgnoreCase("ContaCorrente")) {
            conta = new ContaCorrente(numeroConta, saldoInicial, c);
        } else {
            System.out.println("Tipo de conta inválida!");
        }
        return conta;
    }

    public boolean depositar(ContaAbstrata c, double valor) {
        c.depositar(valor);
        return true;
    }

    public boolean sacar(ContaAbstrata c, double valor) {
        if (valor <= c.obterLimite()) {
            c.sacar(valor);
            return true;
        } else {
            System.out.println("\nSaque inválido! Valor excede o limite da conta.");
            return false;
        }
    }
}
