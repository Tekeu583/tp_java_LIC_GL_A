// encoding: UTF-8
import java.util.Scanner;

public class Exercice5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String chaine;
        System.out.println("Entrer votre chaine de caractere: ");
        chaine = sc.nextLine();
        sc.close();
        if(chaine.length()>10){
            System.out.println(chaine.substring(0,10)+"...");
        }
    }
}
