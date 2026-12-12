package org.example.encapsulamento;

public class Main {

    public static void main(String[] args) {

        System.out.println("--- Exercício 1: Private ---");

        ContaBancaria c = new ContaBancaria();

     
        System.out.println("\n--- Exercício 2: Getters ---");

        System.out.println("Titular: " + c.getTitular());
        System.out.println("Saldo: " + c.getSaldo());

        System.out.println("\n--- Exercício 3: Setter ---");

        c.setTitular("");
        System.out.println("Titular: " + c.getTitular());

        c.setTitular("Ana");
        System.out.println("Titular: " + c.getTitular());


        System.out.println("\n--- Exercício 4: Depósito e saque ---");

        c.depositar(500);
        System.out.println("Saldo: " + c.getSaldo());

        c.depositar(-100);

        c.sacar(2000);

        c.sacar(200);
        System.out.println("Saldo: " + c.getSaldo());

  
        System.out.println("\n--- Exercício 5: Produto ---");

        Produto produto = new Produto();


        System.out.println(produto.nome);
        System.out.println(produto.preco);


        System.out.println("\n--- Exercício 6: Número da conta ---");

        System.out.println("Numero da conta: " + c.getNumeroConta());

    }
}