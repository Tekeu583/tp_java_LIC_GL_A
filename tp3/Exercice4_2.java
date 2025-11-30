import java.util.*;
public class Exercice4_2 {
    public static List<Integer> positions(String mots, char leter){
        List<Integer> position= new ArrayList<>();
        char[] ca = mots.toCharArray();
        for (int i=0;i<ca.length;i++){
            if(leter==ca[i]){
                position.add(i);
            }
        }
        return position;
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        List<Integer> pos= new ArrayList<>();
        StringBuilder liste_lettre= new StringBuilder();
        String lettre, mot="anticonstitutionnellement";
        char  c[];
        System.out.println("entrer une lettre: ");
        lettre=sc.nextLine();
        
        c =mot.toCharArray();
        for (int i=0;i<c.length;i++){
            liste_lettre.append('#');
        }


        while (!liste_lettre.toString().equals(mot)){
            char leter = lettre.isEmpty() ? '\0' : lettre.charAt(0);
            pos = positions(mot, leter);
            if (liste_lettre.indexOf(String.valueOf(leter)) == -1) {
                for (int i = 0; i < pos.size(); i++) {
                    liste_lettre.setCharAt(pos.get(i), leter);
                }
            }
            if(!liste_lettre.toString().equals(mot)){
                System.out.println("entrer une nouvelle lettre car le mot n'est pas encore complet : ");
                lettre=sc.nextLine();
            }

        }
        sc.close();

        System.out.print("\nle mot chercher est : ");
        for (int i=0;i<liste_lettre.length();i++){
            System.out.print(liste_lettre.charAt(i)+" ");
        }
        

    }

}
