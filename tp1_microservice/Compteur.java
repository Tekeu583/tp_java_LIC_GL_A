import java.util.Scanner;
public class Compteur{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int nb;
        System.out.print("entrer un nombre dont vous souhaiter faire l'affichage jusqu'a la: ");
        nb=sc.nextInt();
        sc.close();
        for (int i=0; i<=20; i++){
            System.out.println(+i);
        }
        System.out.println("\n");
        for (int j=0;j<nb;j++){
            System.out.println(+j);
        }
    }
}