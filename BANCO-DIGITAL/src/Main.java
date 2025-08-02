//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cliente julio = new Cliente();
        julio.setNome("Julio");
        Conta cc = new ContaCorrente(julio);
        cc.depositar(100);
        ContaPoupanca poupanca = new ContaPoupanca(julio);
        cc.transferir(99,poupanca);
        poupanca.aplicarRendimento();
        cc.ImprimirExtrato();
        poupanca.ImprimirExtrato();
    }
}