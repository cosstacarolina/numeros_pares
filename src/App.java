/*Faça um programa que leia N números inteiros e armazene-os em um vetor. Em seguida, mostre na 
tela todos os números pares, e também a quantidade de números pares. */

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade de números que deseja ler: ");
        int n = sc.nextInt();

        int vetor[] = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Digite um número: ");
            vetor[i] = sc.nextInt();
        }

        int numerospares = 0;

        System.out.print("Números pares: ");
        for (int i = 0; i < n; i++) {
            if (vetor[i] % 2 == 0){
                System.out.print(vetor[i] + " ");
                numerospares++;
            }
        }

        System.out.println();
        System.out.println("Quantidade de números pares: " + numerospares);


        sc.close();
    }
}
