import java.util.Scanner;

public class Exercice9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int nb,n;
        System.out.println("dessin d'un figure geometrique \n1- carre \n2-triangle \n3-pyramide \n4- quitter \n Taper le numero de votre choix: ");
        nb=sc.nextInt();
        
        if (nb==1) {
            System.out.println("entrer le nombre de ligne: ");
            n=sc.nextInt();
            //le carre
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    System.out.print(" * ");
                }
                System.out.println();
            }
        }else if(nb==2){
            System.out.println("entrer le nombre de ligne: ");
            n=sc.nextInt();
            //triangle
            for(int i=0;i<n;i++){
                for(int j=0;j<=i;j++){
                    System.out.print(" * ");
                }
                System.out.println();
            }
        }else if(nb==3){
            System.out.println("entrer le nombre de ligne: ");
            n=sc.nextInt();

            int k=2*n-2;
            for(int i=0;i<n;i++){
                for(int j=0;j<k;j++)
                System.out.print(" ");
                k=k-1;
                for(int j=0;j<i+1;j++)
                System.out.print("* ");
                System.out.println();
            }       

        }else if(nb==4){
            sc.close();
            return;
        }
        sc.close();
    }
}
