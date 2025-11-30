import java.util.Scanner;
public class Phrase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String chaine;
        System.out.println(" Entrer une phrase: ");
        chaine=sc.nextLine();
        sc.close();
        if(chaine.length()<20){
            System.out.println("phrase courte ");
        }else if(chaine.length()<50){
            System.out.println("phrase de longueur moyenne  ");
        }else if(chaine.length()>50){
            System.out.println("phrase longue ");
        }

    }
    
}
