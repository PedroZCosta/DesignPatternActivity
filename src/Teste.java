public class Teste {
    public static void main(String[] args) {
        // Cria o banco
        IBancoGeral banco = new BancoItau();

        // Cria um cliente
        Cliente cliente1 = new Cliente("Pedro Henrique", "123.456.789-00");
        Cliente cliente2 = new Cliente("Luiza Bedin", "123.431.456-00");

        // Abre uma conta poupança
        ContaAbstrata poupanca = banco.abrirConta(cliente1, "001", 1000.0, "Poupança");

        // Abre uma conta corrente
        ContaAbstrata corrente = banco.abrirConta(cliente2, "002", 500.0, "ContaCorrente");

        // Operações com a poupança
        System.out.println("\n--- Operações na Poupança ---");
        banco.depositar(poupanca, 200.0);
        banco.sacar(poupanca, 100.0);

        // Operações com a conta corrente
        System.out.println("\n--- Operações na Conta Corrente ---");
        banco.depositar(corrente, 100.0); // é depositado
        banco.sacar(corrente, 700.0); // valor excedido

        // Saldo final
        System.out.println("\n--- Saldos finais ---");
        System.out.println("Saldo Poupança: R$" + poupanca.getSaldo());
        System.out.println("Saldo Conta Corrente: R$" + corrente.getSaldo());
    }
}