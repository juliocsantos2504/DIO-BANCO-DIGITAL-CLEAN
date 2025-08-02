public class ContaPoupanca extends Conta {
    private double taxaRendimento = 0.005;
    private double rendimentoAplicado = 0;

    public ContaPoupanca(Cliente cliente) {
        super(cliente);
    }

    public void aplicarRendimento() {
        double rendimento = this.getSaldo() * taxaRendimento;
        this.depositar(rendimento);
        rendimentoAplicado = rendimento;
    }

    @Override
    public void ImprimirExtrato() {
        System.out.println("=== Extrato Conta Poupanca ===");
        super.ImprimirInfosComuns();
        System.out.printf("Rendimento aplicado no mês: %.2f%n", rendimentoAplicado);
    }
}
