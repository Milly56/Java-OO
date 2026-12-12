package org.example.interfaces;

public class Carro implements Veiculo {

    @Override
    public void ligar() {
        System.out.println("Carro ligado!");
    }

    @Override
    public void acelerar() {
        System.out.println("Carro acelerando!");
    }
}