import java.util.Scanner;

public class Nom {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String noms,prenom;
        System.out.println("entrer votre nom: ");
        noms=sc.nextLine();
        System.out.println("votre prenom: ");
        prenom=sc.nextLine();
        sc.close();
        noms=noms.toUpperCase();
        prenom=prenom.substring(0,1).toUpperCase() + prenom.substring(1).toLowerCase();

        System.out.println(noms+"("+noms.length()+")   "+prenom+"("+prenom.length()+")");
    }
}
