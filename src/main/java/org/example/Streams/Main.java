package org.example.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {


        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> pares = numeros.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Números pares: " + pares);



        List<String> frutas = Arrays.asList(
                "maçã", "banana", "uva", "morango"
        );

        frutas.stream()
                .map(fruta -> fruta.toUpperCase())
                .forEach(fruta -> System.out.println(fruta));


        List<String> cidades = Arrays.asList(
                "São Paulo", "Rio de Janeiro", "Salvador",
                "Recife", "Santos", "Curitiba"
        );

        long quantidade = cidades.stream()
                .filter(cidade -> cidade.startsWith("S"))
                .count();

        System.out.println("Quantidade de cidades com S: " + quantidade);
    }
}