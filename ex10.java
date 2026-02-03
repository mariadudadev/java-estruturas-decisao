package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex10 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        int operacao;
        float num1 = 0, num2 = 0;
        float soma = 0, subtracao = 0, multiplicacao = 0, divisao = 0;

        System.out.printf("1:Soma\n2:Subtracao\n3:Multiplicacao\n4:Divisao\n");
        operacao = sc.nextInt();

        if(operacao<=4){
        System.out.println("Digite um numero");
        num1 = sc.nextFloat();

        System.out.println("Digite um numero");
        num2 = sc.nextFloat();
        }

        else
            System.out.println("Codigo invalido");

        switch (operacao){
            case 1:
                soma = num1 + num2;
                System.out.printf("%.2f", soma);
                break;

            case 2:
                subtracao = num1 - num2;
                System.out.printf("%.2f", subtracao);
                break;

            case 3:
                multiplicacao = num1 * num2;
                System.out.printf("%.2f", multiplicacao);
                break;

            case 4:
                if(num2==0)
                    System.out.println("Erro");
                else
                    divisao = num1/num2;
                    System.out.printf("%.2f", divisao);
                    break;

            default:
                break;
        }

        sc.close();
    }
    
}
