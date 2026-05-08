package exercicios_lista10;

import java.util.Arrays;
import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[]vet=new int[10];
        int[]vet2=new int[10];
        int soma=0;
        for (int i=0;i<vet.length;i++){
            System.out.println("Digite o "+(i+1)+"° numero.");
            vet[i]=sc.nextInt();
            soma+=vet[i];
            vet2[i]=soma;
        }
        System.out.println("A soma prefixada e: "+Arrays.toString(vet2));
        sc.close();
    }
}
