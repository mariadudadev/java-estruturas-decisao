package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex11 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int baseMaior = 0, baseMenor = 0, altura = 0, area = 0;

        System.out.println("Base maior:");
        baseMaior = sc.nextInt();

        System.out.println("Base menor:");
        baseMenor = sc.nextInt();

        System.out.println("Altura:");
        altura = sc.nextInt();

        if(baseMaior>0 && baseMenor>0 && altura>0){
        area = ((baseMaior + baseMenor) * altura) / 2;
        System.out.printf("%d metros²\n", area );
        }
        else
            System.out.println("Valores invalidos\n");

        sc.close();
    }
    
}
