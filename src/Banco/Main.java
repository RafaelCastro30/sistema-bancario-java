package Banco;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        BancoService banquinho = new BancoService();

       banquinho.criarContaCorrente("Rafael", 20000, 200000);
       banquinho.criarContaCorrente("Alvaro", 10000, 300000);

        banquinho.transferir(1, 2, 1000);
        banquinho.listarContas();
    }
}
