package Banco;

public class ContaPoupanca extends Conta{

    public ContaPoupanca(String titular,double saldo) {
        super(titular,saldo);
    }

    public void render(double juros) {
        if(juros > 0) {
            double total = this.getSaldo() * juros;
            this.setSaldo(this.getSaldo() + total);
        } else {
            System.out.println("Juros inválido");
        }

    }

    @Override
    public void calcularTaxa() {
        render(0.05);
    }
}
