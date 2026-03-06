package br.com.projeto.main;

import br.com.projeto.main.model.Aluno;
import br.com.projeto.main.model.Notas;
import br.com.projeto.main.service.Situacao;

import java.util.Scanner;

public class Main {
    static void main() {

        Aluno aluno = new Aluno();
        Notas n = new Notas();
        Situacao s = new Situacao();

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        aluno.setNome(sc.nextLine());

        System.out.println("Digite sua idade: ");
        aluno.setIdade(sc.nextInt());

        while (aluno.getIdade() < 0) {
            System.out.println("Idade Incorreta");
            System.out.println("Digite Novamente: ");
            aluno.setIdade(sc.nextInt());
        }

        System.out.println(aluno);

        double nota;

        do {
            System.out.println("Digite a nota do 1º Bimestre: ");
            nota = sc.nextDouble();

            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida. Digite entre 0 e 10.");
            }

        } while (nota < 0 || nota > 10);

        n.setNota1(nota);

        double nota2;

        do {
            System.out.println("Digite a nota do 2º Bimestre: ");
            nota2 = sc.nextDouble();

            if (nota2 < 0 || nota2 > 10) {
                System.out.println("Nota inválida. Digite entre 0 e 10.");
            }

        } while (nota2 < 0 || nota2 > 10);

        n.setNota2(nota2);

        double nota3;

        do {
            System.out.println("Digite a nota do 3º Bimestre: ");
            nota3 = sc.nextDouble();

            if (nota3 < 0 || nota3 > 10) {
                System.out.println("Nota inválida. Digite entre 0 e 10.");
            }

        } while (nota3 < 0 || nota3 > 10);

        n.setNota3(nota3);

        double nota4;

        do {
            System.out.println("Digite a nota do 4º Bimestre: ");
            nota4 = sc.nextDouble();

            if (nota4 < 0 || nota4 > 10) {
                System.out.println("Nota inválida. Digite entre 0 e 10.");
            }

        } while (nota4 < 0 || nota4 > 10);

        n.setNota4(nota4);

        System.out.println("Media: " + n.calcularMedia());

        s.aprovado(n.calcularMedia());

        sc.close();


    }

}