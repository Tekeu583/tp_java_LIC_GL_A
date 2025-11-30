import java.util.Scanner;

public class Exercice7 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String mot,resulString;
        StringBuilder mot_reverse= new StringBuilder();
        char c[];
        System.out.println("entrer un mot");
        mot =sc.nextLine();
        sc.close();
        c=mot.toCharArray();
        for (int i=mot.length()-1; i>=0; i--){
            mot_reverse.append(c[i]);
        }
        resulString=mot_reverse.toString();
        System.out.println(resulString);
        if(mot.equals(resulString)){
            System.out.println(" le mot: '"+mot+"' est un palindrome");
        }else{
            System.out.println(" le mot: '"+mot+"' n'est un palindrome");
        }
        

    }
}
