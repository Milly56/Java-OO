package org.example.heranca;

public class Main {

    public static void main(String[] args) {

        Aluna aluna1 = new Aluna();

        aluna1.nome = "Ana";
        aluna1.idade = 20;

        aluna1.apresentar();

        aluna1.curso = "Ciência da Computação";

        aluna1.apresentar();
        aluna1.estudar();


        Professora professora = new Professora();

        professora.nome = "Flora";
        professora.idade = 35;
        professora.disciplina = "Programação";

        professora.apresentar();
        professora.lancarNota(aluna1.nome, 9.5);

        System.out.println("\n--- Comparando apresentação ---");

        aluna1.apresentar();
        professora.apresentar();

        System.out.println("\n--- Herança em cadeia ---");

        Diretora carla = new Diretora();

        carla.nome = "Carla";

        carla.baterPonto();
        carla.aprovarFerias("Ana");
        carla.definirMeta("Aumentar a produtividade");

        System.out.println("\n--- Gerente com interfaces ---");

        Gerente gerente = new Gerente();

        gerente.nome = "Carlos";

        gerente.baterPonto();
        gerente.aprovarFerias("Maria");
        gerente.notificar("Reunião às 14 horas.");
        gerente.exportar();
    }
}