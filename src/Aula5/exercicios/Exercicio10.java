package Aula5.exercicios;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matriz = new int [3][3];
        int contador = 1;
        int maior = 0;

        System.out.println("Digite os 9 números inteiros da matriz:");

        for (int l = 0; l < matriz.length; l++) {
            for (int c = 0; c < matriz[l].length; c++) {
                System.out.print("Valor " + (contador++) + ": ");
                matriz[l][c] = sc.nextInt();

                if(matriz[l][c] > maior){
                    maior = matriz[l][c];
                } else if(matriz[l][c] < maior){
                    maior = matriz[l][c];
                }
            }
        }
        System.out.println("O maior valor armazenado na matriz é: " + maior);
        sc.close();
    }
}
