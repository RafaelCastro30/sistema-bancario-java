package Banco;

import java.util.ArrayList;
import java.util.List;

public class BancoService {

    private List<Conta> contas = new ArrayList<>();

    public void criarContaCorrente(String titular, double saldo, double limite){
        ContaCorrente conta = new ContaCorrente(titular, saldo, limite);
        contas.add(conta);
    }

    public void criarContaPoupanca(String titular, double saldo){
        ContaPoupanca conta = new ContaPoupanca(titular, saldo);
        contas.add(conta);
    }

    public void listarContas(){
        for(Conta conta : contas){
            System.out.println(conta);
            if(conta instanceof ContaCorrente){
                ContaCorrente cc = (ContaCorrente) conta;

                System.out.println("Limite: " + cc.getLimite());
            }
        }
    }

    public void buscarConta(int id){
        boolean x = false;
        for(Conta conta : contas) {
           if(conta.getId() == id){
               x = true;
               System.out.println(conta.getTitular() + " encontrado");
               System.out.println("Saldo: " + conta.getSaldo());
            }
        }
        if(x == false){
            System.out.println("Inválido");
        }
}
    public void transferir(int id, int idD, double saldo){
        Conta contaX, contaY;
        contaX = null;
        contaY = null;
        for(Conta conta : contas) {
            if(conta.getId() == id){
               contaX = conta;
            }
            if(conta.getId() == idD) {
                contaY = conta;
            }
        }
        if(contaX == null){
            System.out.println("ID não encontrado");
            return;
        }
        if(contaY == null){
            System.out.println("ID destinatário não encontrado");
            return;
        }
            contaX.transferir(contaY, saldo);
            System.out.println("Saldo novo: " + contaX.getSaldo());
    }



}



//public void transferir(String titular, String destinatario, double valor){
//
//    Conta contaX = buscarConta(titular);
//    Conta contaY = buscarConta(destinatario);
//
//    if(contaX == null){
//        System.out.println("Titular não encontrado");
//        return;
//    }
//
//    if(contaY == null){
//        System.out.println("Destinatário não encontrado");
//        return;
//    }
//
//    contaX.transferir(contaY, valor);
//}


