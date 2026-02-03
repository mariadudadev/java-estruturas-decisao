package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex06 {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner ( System.in);

        float nota1, nota2, nota3, mediaPonderada;

        System.out.println("NOTA 1:");
        nota1 = sc.nextFloat();

        System.out.println("NOTA 2:");
        nota2 = sc.nextFloat();

        System.out.println("NOTA 3:");
        nota3 = sc.nextFloat();
        
        mediaPonderada= (nota1 + nota2 + nota3 * 2) / (float)4.00;

        System.out.printf("Media final: %.2f\n", mediaPonderada);

        if(mediaPonderada>=60)
            System.out.println("Aluno aprovado!");
        else
            System.out.println("Aluno reprovado!");

         
   
        sc.close();
    
    }
}
