package org.example.polimorfismo;

public class Professora extends Pessoa {
    public String disciplina;

    public void lancarNota(String aluna, double nota) {
        System.out.printf("%s lançou nota %.1f para %s%n", nome, nota, aluna);
    }

   
   public void apresentar(String cargo) {
    System.out.println("Oi, sou " + nome + ", " + cargo);
}
}