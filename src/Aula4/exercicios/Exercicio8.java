package Aula4.exercicios;

import java.util.Scanner;

public class Exercicio8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pares = 0;
        int impares = 0;

        System.out.println("Digite 10 números inteiros:");

        for (int cont = 1; cont <= 10; cont++) {
            System.out.print("Número " + cont + ": ");
            int numero = sc.nextInt();

            if (numero % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("\nQuantidade de pares: " + pares);
        System.out.println("Quantidade de ímpares: " + impares);

        sc.close();
    }
}
