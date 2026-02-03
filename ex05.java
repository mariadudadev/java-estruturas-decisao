package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex05{
    public static void main (String[]  args){
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        double salario, prestacao;

        System.out.println("Digite o valor do salario:");
        salario =  sc.nextDouble();
        
        System.out.println("Digite o valor da prestacao:");
        prestacao = sc.nextDouble();

        if(prestacao>salario*0.2)
            System.out.println("Emprestimo nao concedido!");

        else
            System.out.println("Emprestimo concedido!");

        sc.close();

    }

}