package Aula5.exercicios;


import java.util.Scanner;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int pares = 0;
        int contador = 1;

        System.out.println("Digite os 16 números inteiros da matriz:");

        for (int l = 0; l < matriz.length; l++) {
            for (int c = 0; c < matriz[l].length; c++) {
                System.out.print("Valor " + (contador++) + ": ");
                matriz[l][c] = sc.nextInt();

                if (matriz[l][c] % 2 == 0) {
                    pares++;
                }
            }
        }

        System.out.println("Quantidade de números pares na matriz: " + pares);
        sc.close();
    }
}
