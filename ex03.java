package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex03 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        int numero1, numero2, diferenca;

        System.out.println("Digite o primeiro numero:");
        numero1 = sc.nextInt();

        System.out.println("Digite o segundo numero:");
        numero2 = sc.nextInt();

        if(numero1>numero2){
            diferenca = numero1 - numero2;
            System.out.println("Maior: " + numero1);
            System.out.println("Difenca: " + diferenca);
        }

        else{
            diferenca = numero2 - numero1;
            System.out.println("Maior: " + numero2);
            System.out.println("Diferenca: " + diferenca);
        }

       sc.close(); 

    }    
}
