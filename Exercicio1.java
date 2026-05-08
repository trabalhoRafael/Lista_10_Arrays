package exercicios_lista10;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[10];
        double soma = 0;
        for (int i = 0; i < 10; i++) {
            System.out.println("Digite o " + (i + 1) + " numero.");
            n[i] = sc.nextInt();
            soma += n[i];
        }
        System.out.println("A soma dos numeros foi de: " + soma);
        soma = soma / 10;
        System.out.println("A media dos numeros foi de: " + soma);
        sc.close();
    }
}
