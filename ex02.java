package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex02 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc =  new Scanner(System.in);

        float numero;

        System.out.println("Digite um numero:");
        numero = sc.nextInt();

        if((float)numero%3==0)
            System.out.println("Numero divisivel por 3");

        else
            System.out.println("Numero nao divisivel por 3");

        sc.close();

    }
}
