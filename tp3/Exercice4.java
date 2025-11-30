import java.util.Scanner;
import java.util.*;
public class Exercice4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        // StringBuilder liste_mot= new StringBuilder();
        List<Integer> position= new ArrayList<>();
        String mot;
        System.out.println("entrer un mot: ");
        mot=sc.nextLine();
        char  lettre='b',c[];
        sc.close();
        c =mot.toCharArray();
        
        for (int i=0;i<c.length;i++){
            if(lettre==c[i]){
                position.add(i);
            }
        }
        System.out.println("la lettre "+lettre+" se trouve a la position "+position+" dans le mot "+mot);
    }
}
