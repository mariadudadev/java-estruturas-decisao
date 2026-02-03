package pratica_02;

import java.util.Locale;
import java.util.Scanner;

public class ex01{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.println("Digite um numero inteeiro:");
        numero = sc.nextInt();

        if(numero>0){
            if(numero%2==0)
                System.out.println("Numero par");
            else
                System.out.println("Numero impar");
        }
        else
            System.out.println("Digite um numero positivo");
        
        sc.close();
    }
}