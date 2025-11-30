import java.util.Scanner;
public class Pair_impair{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int nb;
        System.out.print("Entrer un nombre: ");
        nb=sc.nextInt();
        sc.close();
        if(nb%2 ==0){
            System.out.println("le nombre "+nb +" est pair");
            int cpt=0;
            while(cpt<10){
                System.out.print( +nb +" - ");
                nb+=2;
                cpt++;
            }
        }else{
            System.out.println("Le nombre "+nb+" est impair");
            int i=0;
            while(i<10){
                System.out.print( +nb +" - ");
                nb+=2;
                i++;

            }
        }
    }
}