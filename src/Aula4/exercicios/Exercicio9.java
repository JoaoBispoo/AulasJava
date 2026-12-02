package Aula4.exercicios;

import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero = (int) (Math.random() * 100) + 1;
        int palpite;
        int tentativas = 0;

        System.out.println("Tente adivinhar o número secreto entre 1 e 100!");

        do {
            System.out.print("Digite seu palpite: ");
            palpite = sc.nextInt();
            tentativas++;

            if (palpite < numero) {
                System.out.println("O número secreto é MAIOR.");
            } else if (palpite > numero) {
                System.out.println("O número secreto é MENOR.");
            }

        } while (palpite != numero);

        System.out.println("\nParabéns! Você acertou o número " + numero + " em " + tentativas + " tentativas.");
        sc.close();
    }
}
