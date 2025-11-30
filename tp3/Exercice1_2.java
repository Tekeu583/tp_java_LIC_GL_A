import java.util.List;
import java.util.ArrayList;

public class Exercice1_2 {
    public static void main(String[] args) {
        
        // ArrayList<Integer> tabInt = new ArrayList<>();
        // ArrayList<Integer> tabImpair = new ArrayList<>(); 
        // ArrayList<Integer> tabPair = new ArrayList<>();
        List<Integer> tabInt = new ArrayList<>();
        List<Integer> tabImpair = new ArrayList<>(); 
        List<Integer> tabPair = new ArrayList<>();
        for(int i=0;i<10;i++){
            tabInt.add((int)(Math.random()*101));
        }
        int som,max,min,prod;
        max=tabInt.get(0);
        min=tabInt.get(0);
        prod=1;
        som=0;

        for(int i=0;i<10;i++){
            som+=tabInt.get(i);
            prod*=tabInt.get(i);
            if(min>tabInt.get(i)){
                min=tabInt.get(i);
            }
            if ((max<tabInt.get(i))) {
                max=tabInt.get(i);
            }
            if (tabInt.get(i)%2==0) {
                tabPair.add(tabInt.get(i));
            }
            if (tabInt.get(i)%2 !=0) {
                tabImpair.add(tabInt.get(i));
            }
        }
        System.out.println("\nle max est: "+max+" \nle min est "+min+" \nla somme est "+som+" \nle produit est "+prod+" \n \nle tableau d'origne est : \n");
        for(int i=0;i<10;i++){
            System.out.print(tabInt.get(i) +" ");
        }
        System.out.println("\ntableau impair\n");
        for(int i=0;i<tabImpair.size();i++){
            System.out.print(tabImpair.get(i)+" ");
        }
        System.out.println("\ntableau pair\n");
        for(int i=0;i<tabPair.size();i++){
            System.out.print(tabPair.get(i)+" ");
        }
    }
}
