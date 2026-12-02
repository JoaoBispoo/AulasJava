package Aula5.exercicios;


import java.util.Scanner;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double [][] matriz = new double [2][2];

        System.out.println("Digite os valores da matriz: ");
        int contador = 0;

        for (int l = 0; l < matriz.length; l++) {
            double soma = 0;

            for (int c = 0; c < matriz.length; c++) {
                System.out.print("Valor " + (contador++) + ": ");
                matriz[l][c] = sc.nextDouble();
                soma += matriz[l][c];
            }
            System.out.println("Soma linha " + l + ": " + soma);
        }
        sc.close();
    }
}
