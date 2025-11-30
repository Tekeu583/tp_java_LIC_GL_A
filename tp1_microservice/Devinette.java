import java.util.Scanner;
public class Devinette{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int Nbaleatoire=(int)(Math.random()*10+1);
        int valeur,i=1;
        System.out.println("pour gagner, vous devez trouver le bon nombre entier entre 1 et 10");
        valeur=sc.nextInt();
        sc.close();
        while(valeur !=Nbaleatoire){
            i++;
            valeur=sc.nextInt();
        }

        System.out.print("Vous avez reussi avec : "+i+" essais la reponse est "+Nbaleatoire);
    }

}