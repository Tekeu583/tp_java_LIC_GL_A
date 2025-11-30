import java.util.Scanner;
public class Exercice0{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int Nbaleatoire=(int)(Math.random()*101);
        int valeur,i=1;
        System.out.println("pour gagner, vous devez trouver le bon nombre entier entre 0 et 100");
        valeur=sc.nextInt();
        sc.close();
        while(valeur !=Nbaleatoire){
            i++;
            valeur=sc.nextInt();
        }

        System.out.print("Nombre trouvé en "+i+" tirages aléatoires ");
    }

}