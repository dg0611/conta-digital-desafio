package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cliente venilton = new Cliente();
        Cliente diego = new Cliente();
        venilton.setNome("Venilton");
        diego.setNome("Diego");

        Conta cNova = new ContaCorrente(diego);
        Conta cc = new ContaCorrente(venilton);
        Conta poupanca = new ContaPoupanca(venilton);

        cc.depositar(200);
        cc.transferir(100, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        System.out.println(cc.trasferirViaPix(80,cNova));;
        cNova.imprimirExtrato();
        cc.imprimirExtrato();

    }
}