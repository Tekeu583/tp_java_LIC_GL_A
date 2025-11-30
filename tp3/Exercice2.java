import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class Exercice2 {
    public static void main(String[] args) {
        List<String> pays= new ArrayList<>(Arrays.asList("France","Allemagne","Russie","USA","Chine"));
        List<Integer> population= new ArrayList<>(Arrays.asList(62,82,288,200,1290));
        HashMap<String, Integer> Hasher= new HashMap<>();
        int nbpop= population.get(0),pos=0;

        for(int i=0;i<pays.size();i++){
            if(population.get(i)<nbpop){
                nbpop=population.get(i);
                pos=i;
            }
        }
        System.out.println("\n( "+pays.get(pos)+" : "+population.get(pos)+" millions )");
        
        for(int i=0;i<pays.size();i++){
            if(population.get(i)>200){
                System.out.print("  ( "+pays.get(i)+" : "+population.get(i)+" millions )");
            }
        }
        for(int i=0;i<pays.size();i++){
            Hasher.put(pays.get(i),population.get(i));
        }
        System.out.println("\n"+Hasher);

    }
}
