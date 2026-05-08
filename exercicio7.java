package exercicios_lista10;

import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] a= {'A','A','B','D','A','A','B','D','C','A'};
        char[] b= new char[10];
        int acertos=0;
        for (int i=0;i<a.length;i++){
            System.out.println("Digite a sua resposta em MAIUSCULO da "+(i+1)+"° questão.");
            b[i]=sc.next().charAt(0);
            if (b[i]==a[i]){
                acertos++;
            }
        }
        System.out.println("Voce acertou "+acertos+" questões.");
        sc.close();
    }
}
