package org.example.lambd;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.function.Function;

public class Main {

    public static void main(String[] args) {

        Runnable acao = () -> System.out.println("Executando tarefa");

        Runnable segundaAcao = () -> System.out.println("Segunda tarefa executada");

        acao.run();
        segundaAcao.run();


        Consumer<String> saudacao = (nome) -> System.out.println("Olá, " + nome);

        saudacao.accept("Flora");

        Consumer<String> maiusculo = (nome) -> System.out.println(nome.toUpperCase());

        maiusculo.accept("Flora");

        Supplier<String> avisoSistema = () -> "Aviso: O sistema está online!";

        System.out.println(avisoSistema.get());

        Supplier<Integer> geradorNumero = () -> new Random().nextInt(100);

        System.out.println("Primeira chamada: " + geradorNumero.get());
        System.out.println("Segunda chamada: " + geradorNumero.get());



        Predicate<Integer> maiorQueDez = (numero) -> numero > 10;

        System.out.println("O número 5 é maior que 10? " + maiorQueDez.test(5));
        System.out.println("O número 15 é maior que 10? " + maiorQueDez.test(15));

        Predicate<String> textoVazio = (texto) -> texto.isEmpty();

        System.out.println("A String está vazia? " + textoVazio.test(""));
        System.out.println("A String Java está vazia? " + textoVazio.test("Java"));


        Function<Integer, String> formatarNota =
                (numero) -> "Nota fiscal nº: " + numero;

        String notaFormatada = formatarNota.apply(1542);

        System.out.println(notaFormatada);

        Function<String, Integer> contarLetras =
                (palavra) -> palavra.length();

        Integer totalLetras = contarLetras.apply("Professor");

        System.out.println("A palavra Professor tem " + totalLetras + " letras.");
    }
}