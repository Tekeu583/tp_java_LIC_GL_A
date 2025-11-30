import java.util.Scanner;
public class Multiple{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int nb,maxi;
        System.out.print("Entrer le nombre dont vous voulez les multiples: ");
        nb=sc.nextInt();
        System.out.print("Entrer la limite: ");
        maxi=sc.nextInt();
        sc.close();
        for (int i=0;i<=maxi;i++){
            if(i%nb ==0){
                System.out.println(i+ " ");
            }
        }
    }
}