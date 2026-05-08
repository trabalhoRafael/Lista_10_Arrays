package exercicios_lista10;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random numeros = new Random();
        int a = numeros.nextInt(100);
        System.out.println("Gerador de numeros, 20 numeros e vamos separar os numeros pares.");
        int[] n = new int[20];
        int[] pares = new int[20];
        for (int i = 0; i < 20; i++) {
            n[i] = numeros.nextInt(100);
            if (n[i] % 2 == 0) {
                pares[i] = n[i];
            }
        }
        System.out.println("Todos os numeros foram: "+Arrays.toString(n));

        for (int valor:pares){//For each feito para percorrer listas e vetores
            if (valor != 0){
                System.out.print("[" +valor+ "],");
            }
        }
        sc.close();
    }
}
