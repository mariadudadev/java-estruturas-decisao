package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex08 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codigo;

        System.out.println("Digite o codigo:");
        codigo = sc.nextInt();

        switch (codigo){

            case 1:
                System.out.println("Alimento nao perecivel");
                break;
            
                case 2 :
                System.out.println("Alimento perecivel");
                break;

            case 3:
                System.out.println("Higiene pessoal");
                break;
            case 4:
                System.out.println("Material de limpeza");
                break;
            
            default:
                System.out.println("Codigo invalido");
                break;
        }

        sc.close();
    }
    
}
