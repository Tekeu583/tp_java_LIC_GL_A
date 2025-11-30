import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
import java.util.List;

public class Exercice3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String phrase;
        List<String> listes= new ArrayList<>();
        List<Integer> tailles= new ArrayList<>();
        HashMap<Integer, Integer> masher= new HashMap<>();
        System.out.println("entrer une phrase: ");
        phrase=sc.nextLine();
        sc.close();
        listes=Arrays.asList(phrase.split("[\\s']"));

        for (int i =0; i<listes.size(); i++){
            tailles.add(listes.get(i).length());
        }
        System.out.println(phrase+" \n"+listes+" \n"+tailles);

        for (String mot:listes){
            int taille=mot.length();
            if(taille>0){
                masher.put(taille, masher.getOrDefault(taille,0 )+1);
            }
        }
        for(HashMap.Entry<Integer,Integer> mot:masher.entrySet()){
            System.out.println(mot.getKey() +" = "+mot.getValue()+" ("+mot.getValue()+" mots de "+mot.getKey()+" lettres");

        }

            


    }
}
