package pratica_02;
import java.util.Scanner;

public class ex15 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int litros = 0, km = 0, consumo = 0;

        System.out.println("Distancia em km:");
        km = sc.nextInt();

        System.out.println("Litros:");
        litros = sc.nextInt();

        consumo = km/litros;

        if(consumo<8)
            System.out.println("Venda o carro!");

        else if(consumo>8 && consumo<12)
            System.out.println("Economico!");

        else if(consumo>12)
            System.out.println("Super economico!");

        sc.close();
    }
    
}
