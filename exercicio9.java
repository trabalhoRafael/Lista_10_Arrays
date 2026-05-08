package exercicios_lista10;

import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] a = new char[15];
        int cont=0;
        for (int i = 0; i < a.length; i++) {
            System.out.println("Digite a " + (i + 1) + "° letra (em MAIUSCULO).");
            a[i] = sc.next().charAt(0);
            if (a[i]=='A'|| a[i]=='E'||a[i]=='O'||a[i]=='I'||a[i]=='U'){
                cont++;
            }
        }
        System.out.println("Numero de vogais digitadas: "+cont);
        sc.close();
    }
}
