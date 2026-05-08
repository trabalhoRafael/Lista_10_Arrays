package exercicios_lista10;

import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[15];
        for (int i = 0; i < 15; i++) {
            System.out.println("Digite o " + (i + 1) + "° numero.");
            n[i] = sc.nextInt();
        }
        int maior = n[0];
        int menor = n[0];
        for (int i = 1; i < 15; i++) {
            maior = Math.max(maior, n[i]);
            menor = Math.min(menor, n[i]);
        }
        for (int i = 0; i < 15; i++) {
            if (n[i] == maior) {
                System.out.println("O maior é: " + maior + " e esta na posição: " + (i + 1));
            }
            if (n[i] == menor) {
                System.out.println("O menor é: " + menor + " e esta na posição: " + (i + 1));
            }
            sc.close();
        }
    }
}
