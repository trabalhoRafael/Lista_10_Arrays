package exercicios_lista10;

import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = {2, 7, 9, 1, 3, 12, 67, 89, 10, 23};
        System.out.println("Digite um numero.");
        int numero = sc.nextInt();
        int b = 0;
        for (int c : a) {
            if (c == numero) {
                System.out.println("Seu numero esta nos selecionados: " +numero);
                b++;
            }
        }
        if (b == 0) {
            System.out.println("Numero nao esta selecionado !! ");}
            for (int i = 0; i < 10; i++) {
                if (a[i] == numero) {
                    System.out.println("Seu numero esta na posição: " + (i + 1));
                }
            }
            sc.close();
        }
    }
