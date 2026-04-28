package Banco;

public abstract class Conta implements Transferivel{

    private String titular;
    private double saldo;
    private int id;
    private static int contador = 1;

    public static int getContador() {
        return contador;
    }
    public static void setContador(int contador) {
        Conta.contador = contador;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if(valor < 0) {
            System.out.println("Valor inválido!");
        }else {
            this.saldo += valor;
        }
    }

    public void sacar(double valor) {
        if(this.saldo < valor) {
            System.out.println("Saldo insuficiente");
        }else if(valor < 0) {
            System.out.println("Valor Inválido!");
        } else {
            this.saldo -= valor;
        }
    }

    public void exibirSaldo() {
        System.out.println("Saldo da Conta: " + this.saldo);
    }

    public void transferir(Conta conta, double valor) {
        if(valor < 0) {
            System.out.println("Valor inválido");
        }else if(saldo < valor ) {
            System.out.println("Saldo Inválido");
        }else {
            this.saldo -= valor;
            conta.depositar(valor);
        }

    }

    public Conta(String titular, double saldo){
        this.setId(contador);
        contador++;
        this.setTitular(titular);
        this.setSaldo(saldo);
    }

    public abstract void calcularTaxa();

    @Override
    public String toString(){
        return "Titular: " + titular + " ID: " + id + " | Saldo: " + saldo;
    }

}
