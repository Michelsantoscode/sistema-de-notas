package br.com.projeto.main.service;

public class Situacao {

    public static final String VERMELHO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";

    public void aprovado(double media) {
        if (media < 5) {
            System.out.println("Situação: ");
            System.out.println(VERMELHO + "Reprovado");
        } else {
            System.out.println("Situação: ");
            System.out.println(VERDE + "Aprovado");
        }
    }

}

