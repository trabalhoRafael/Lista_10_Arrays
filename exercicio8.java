package exercicios_lista10;

import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[12];

        for (int i = 0; i < n.length; i++) {
            System.out.println("Posição" + (i + 1) + ":");
            n[i] = sc.nextInt();
        }
        for (int i = 0; i < 6; i++) {
            int a = n[i];
            n[i] = n[i + 6];
            n[i + 6] = a;

        }
        System.out.println("\nvector resultante ");
        for (int num : n) System.out.println(num + "");
        sc.close();

    }
}
