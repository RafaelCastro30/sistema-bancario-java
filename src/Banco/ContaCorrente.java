package Banco;

public class ContaCorrente extends Conta {

    private double limite;

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        if(valor < (this.limite + this.getSaldo())) {
            double saldo = this.getSaldo();
            saldo -= valor;
            this.setSaldo(saldo);
        } else {
            System.out.println("Valor inválido de saque!");
        }
    }

    @Override
    public void calcularTaxa() {
        sacar(10);
    }

    public  ContaCorrente(String titular, double saldo, double limite){
        super(titular,saldo);
        this.setLimite(limite);
    }

}
