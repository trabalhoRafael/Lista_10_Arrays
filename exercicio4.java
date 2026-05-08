package exercicios_lista10;

import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] n=new String[10];
        for (int i=0;i<10;i++){
            System.out.println("Digite o nome do "+(i+1)+"° aluno.");
            n[i]=sc.nextLine();
        }
        for (int i=n.length-1;i>=0;i--){
            System.out.print(n[i]+",");
            sc.close();
        }
    }
}
