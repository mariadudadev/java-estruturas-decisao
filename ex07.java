package pratica_02;
import java.util.Locale;
import java.util.Scanner;

public class ex07 {
    public static void main(String[] args){
    
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int num1, num2, num3;

        int menor = 0, meio = 0, maior = 0;

        System.out.println("Digite um numero:");
        num1 = sc.nextInt();

        System.out.println("Digite um numero:");
        num2 = sc.nextInt();
        
        System.out.println("Digite um numero:");
        num3 = sc.nextInt();

        if(num1>num2 && num1>num3){
            maior = num1;
            if(num2>num3){
                meio = num2;
                menor = num3;
            }
            else{
                meio = num3;
                menor = num2;
            }
        }

        else if(num2>num1 && num2>num3){
            maior = num2;
            if(num1>num3){
                meio = num1;
                menor = num3;
            }
            else{
                meio = num3;
                menor = num1;
                }
        }

        else if(num3>num1 && num3>num2){
            maior = num3;
            if(num1>num2){
                meio = num1;
                menor = num2;
            }
            else{
                meio = num2;
                menor = num1;
            }
        }

        System.out.println("Ordem Crescente\n");
        System.out.printf("%d %d %d\n", menor, meio, maior);

        sc.close();

    }
}
