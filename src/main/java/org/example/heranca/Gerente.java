package org.example.heranca;

public class Gerente extends Funcionario implements Notificavel, Exportavel {

    public void aprovarFerias(String quem) {
        System.out.println(nome + " aprovou as férias de " + quem + ".");
    }

    @Override
    public void notificar(String mensagem) {
        System.out.println(nome + " enviou uma notificação: " + mensagem);
    }

    @Override
    public void exportar() {
        System.out.println(nome + " exportou os dados.");
    }
}