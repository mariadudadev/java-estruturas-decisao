package pratica_02;
import java.util.Scanner;

public class ex14 {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int ano = 0, mes = 0, dia = 0;

        System.out.println("Dia");
        dia = sc.nextInt();
        if(dia<1 || dia>31){
            System.out.println("Dia invalido");
            return;
        }    

        System.out.println("Mes");
        mes = sc.nextInt();
        if(mes<1 || mes>12){
            System.out.println("Mes invalido");
            return;
        }

        System.out.println("Ano");
        ano = sc.nextInt();
           
        if(ano>0){

            if(mes==4 || mes==6 || mes==9 || mes==11){
                if(dia<=30)
                    System.out.println("Data valida");
                else
                    System.out.println("Data invalida");
            }

            else if(mes==1 || mes==3 || mes==5 || mes==7 || mes==8 || mes==10 || mes==12){
                    System.out.println("Data valida");
            }

            else if(mes==2){
                if(dia<=28)
                    System.out.println("Data valida");

                else if((ano%400==0 || ano%4==0 && ano%100!=0) && dia<=29)
                    System.out.println("Data valida");

                else
                    System.out.println("Data invalida");
            }
        }

        else
            System.out.println("Ano invalido");

        sc.close();
    }
    
}
