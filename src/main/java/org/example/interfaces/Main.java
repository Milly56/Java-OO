package org.example.interfaces;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== EXERCÍCIO 1 ===");

        Cachorro cachorro = new Cachorro();
        cachorro.emitirSom();

        System.out.println("\n=== EXERCÍCIO 2 ===");

        Animal bidu = new Cachorro();
        Animal salem = new Gato();

        bidu.emitirSom();
        salem.emitirSom();

        System.out.println("\n=== EXERCÍCIO 3 ===");

        ArrayList<Animal> animais = new ArrayList<>();

        animais.add(new Cachorro());
        animais.add(new Gato());

        for (Animal animal : animais) {
            animal.emitirSom();
        }

        System.out.println("\n=== EXERCÍCIO 4 ===");

        ArrayList<Notificacao> notificacoes = new ArrayList<>();

        notificacoes.add(new Email());
        notificacoes.add(new SMS());

        String mensagem = "Sua compra foi aprovada!";

        for (Notificacao notificacao : notificacoes) {
            notificacao.enviar(mensagem);
        }

        System.out.println("\n=== EXERCÍCIO 5 ===");

        ArrayList<Veiculo> veiculos = new ArrayList<>();

        veiculos.add(new Carro());
        veiculos.add(new Moto());

        for (Veiculo veiculo : veiculos) {
            veiculo.ligar();
            veiculo.acelerar();
            System.out.println();
        }
    }
}