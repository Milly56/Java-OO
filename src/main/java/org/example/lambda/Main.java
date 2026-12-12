package org.example.lambda;

public class Main {

    // Questão 4
    public static void repetir(Acao acao) {
        acao.executar();
        acao.executar();
    }

    // Questão 5
    public static void mostrarResultado(Operacao op, int valor) {
        System.out.println(op.aplicar(valor));
    }

    // Questão 6
    public static void executarSe(Condicao cond, int valor, Acao acao) {

        if (cond.testar(valor)) {
            acao.executar();
        }
    }

    public static void main(String[] args) {

        Saudacao saudacao = () -> System.out.println("oi");

        saudacao.executar();

        Impressora maiusculo = (texto) -> System.out.println(texto.toUpperCase());

        Impressora minusculo = (texto) -> System.out.println(texto.toLowerCase());

        maiusculo.imprimir("Java é legal");
        minusculo.imprimir("JAVA É LEGAL");


        Calculo soma = (a, b) -> a + b;

        Calculo multiplicacao = (a, b) -> a * b;

        Calculo maior = (a, b) -> Math.max(a, b);

        System.out.println("Soma: " + soma.calcular(10, 5));
        System.out.println("Multiplicação: " + multiplicacao.calcular(10, 5));
        System.out.println("Maior: " + maior.calcular(10, 5));


        repetir(() -> System.out.println("oi"));


        mostrarResultado(n -> n * 2, 5);

        mostrarResultado(n -> n * n, 5);

        mostrarResultado(n -> -n, 5);



        executarSe(
                n -> n % 2 == 0,
                4,
                () -> System.out.println("é par!")
        );

        executarSe(
                n -> n % 2 == 0,
                7,
                () -> System.out.println("é par!")
        );
    }
}