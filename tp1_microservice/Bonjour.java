import java.util.Scanner;
public class Bonjour{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        String nom;

        System.out.println("Entrer votre nom:");
        nom=sc.nextLine();
        sc.close();
        System.out.println("Bonjour "+nom);
    }
}