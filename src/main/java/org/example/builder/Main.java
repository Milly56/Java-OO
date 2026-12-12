package org.example.builder;


public class Main {
    public static void main(String[] args) {

        Agendamento agendamento1 = Agendamento.builder()
                .nomePet("Thor")
                .servico("banho")
                .horario("14h")
                .perfume(true)
                .laco(true)
                .hidratacao(false)
                .observacao("alérgico a shampoo")
                .desconto(10.0)
                .build();

        Agendamento agendamento2 = Agendamento.builder()
                .nomePet("Luna")
                .servico("tosa")
                .horario("10h")
                .build();

        Agendamento agendamento3 = Agendamento.builder()
                .nomePet("Mel")
                .servico("banho")
                .horario("16h")
                .hidratacao(true)
                .build();

        agendamento1.mostrar();
        agendamento2.mostrar();
        agendamento3.mostrar();
    }
}