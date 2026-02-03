package pratica_02;
import java.util.Scanner;
import java.util.Locale;

public class ex12 {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        int A = 0, B = 0, C = 0;

        System.out.println("A:");
        A = sc.nextInt();

        System.out.println("B:");
        B = sc.nextInt();
        
        System.out.println("C:");
        C = sc.nextInt();

        if(A + B > C && B + C > A && A + C > B ){
            if(A == B && A==C && B==C){
                System.out.println("Triangulo Equilatero");
            }
                
            else if(A==B && A!=C || A==C && A!=B || B==C && B!=A ){
                System.out.println("Triangulo Isoceles");
            }

            else if(A!=B && A!=C && B!=C){
                System.out.println("Triangulo Escaleno");
            }
        }

        else
            System.out.println("Nao e possivel formar um triangulo");

        sc.close();
            
    }
    
}
