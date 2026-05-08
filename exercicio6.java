package exercicios_lista10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];
        int[] b = new int[10];
        int x;
        for (int i = 0; i < a.length; i++) {
            System.out.println("Vetor a " + (i + 1) + ":");
            a[i] = sc.nextInt();
        }
        System.out.println("Escreva um numero para multiplicar os outros 10.");
        x = sc.nextInt();
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i] * x;
            System.out.println("Esse são os numero com resultado multiplicado pelo " +x+ " com resultado :" +b[i] + " ");
        }
    }
}
