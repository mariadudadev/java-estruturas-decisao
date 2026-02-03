package pratica_02;
import java.util.Scanner;

public class ex04 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        char genero;
        int idade, contribuicao;

        System.out.println("Sexo:");
        genero = sc.next().charAt(0);
    
        System.out.println("Idade:");
        idade = sc.nextInt();

        System.out.println("Contribuicao:");
        contribuicao = sc.nextInt();

        if((genero == 'M' && idade  >= 60) || (genero == 'M' && contribuicao >= 30)){
            System.out.println("Aposentadoria aceita");
        }
        else
            System.out.println("Aposentadoria negada");

        if((genero == 'H' && idade  >= 65) || (genero == 'H' && contribuicao >= 35)){
            System.out.println("Aposentadoria aceita");
        }
         else
            System.out.println("Aposentadoria negada");

         sc.close();


    }

    }

    