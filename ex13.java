package pratica_02;
import java.util.Scanner;

public class ex13 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int ano = 0;

        System.out.println("Digite um ano");
        ano = sc.nextInt();

        if(ano%400==0 || ano%4==0 && ano%100!=0)
            System.out.println("Ano bissexto");
        

        else
            System.out.println("Ano nao bissexto");
            
        sc.close();
    }
    
}
