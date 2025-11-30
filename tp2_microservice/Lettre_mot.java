import java.util.Scanner;
public class Lettre_mot {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String mot;
        System.out.println("entrer un mot: ");
        mot= sc.nextLine();
        mot=mot.replaceAll("\\s+","");
        sc.close();
        System.out.println("le dernier caractere est : "+mot.substring(mot.length()-1)+"\n le premier caractere est: "+mot.substring(0,1)+"\n le nombre de lettre de du mot est: "+mot.length());
    }
}
