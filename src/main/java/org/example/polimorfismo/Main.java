package org.example.polimorfismo;

public class Main {

    // Exercício 5 - Método que recebe uma Pessoa
    static void mostrarFicha(Pessoa p) {
        p.apresentar();
    }

    public static void main(String[] args) {

        System.out.println("--- Exercício 1: Calculadora ---");

        Calculadora calculadora = new Calculadora();

        System.out.println("Área do quadrado: " + calculadora.calcularArea(5.0));
        System.out.println("Área do retângulo: " + calculadora.calcularArea(5.0, 3.0));
        System.out.println("Área do círculo: " + calculadora.calcularArea(4));

        System.out.println("\n--- Exercício 2: Painel ---");

        Painel painel = new Painel();

        painel.exibir("Olá, mundo!");
        painel.exibir(25);
        painel.exibir(true);
        painel.exibir(15.75);

        System.out.println("\n--- Exercício 3: Professora e Aluna ---");

        Professora flora = new Professora();

        flora.nome = "Flora";
        flora.idade = 30;
        flora.disciplina = "Java e IA";

        Aluna ana = new Aluna();

        ana.nome = "Ana";
        ana.idade = 20;
        ana.curso = "Ciência da Computação";

        flora.apresentar();
        flora.lancarNota(ana.nome, 9.5);

        ana.apresentar();
        ana.estudar();

        System.out.println("\n--- Exercício 4: Estagiária ---");

        Estagiaria estagiaria = new Estagiaria();

        estagiaria.nome = "Maria";
        estagiaria.idade = 22;

        Pessoa pessoa = estagiaria;

        pessoa.apresentar();

        System.out.println("\n--- Exercício 5: Mostrar ficha ---");

        mostrarFicha(ana);
        mostrarFicha(flora);
        mostrarFicha(estagiaria);


        System.out.println("\n--- Exercício 6: Formas de pagamento ---");

        MeioDePagamento forma;

        forma = new Pix();
        forma.pagar(150.00);

        forma = new Boleto();
        forma.pagar(150.00);
    }
}