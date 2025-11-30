import java.util.Scanner;

public class Exercice6 {
    public static String Capitalized(String chaine){
        StringBuilder result=new StringBuilder();
        boolean Capitalizenext= true;
        for (char c:chaine.toCharArray()){
            if(Character.isLetter(c)){
                if(Capitalizenext){
                    result.append(Character.toUpperCase(c));
                    Capitalizenext=false;
                }else{
                    result.append(Character.toLowerCase(c));
                }
            }else{
                result.append(c);
                if ((c == ' ' || c == '-')) {
                    Capitalizenext=true;
                }
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String noms,prenom;
        System.out.println("entrer votre nom: ");
        noms=sc.nextLine();
        System.out.println("votre prenom: ");
        prenom=sc.nextLine();
        sc.close();
        noms=noms.toUpperCase();
        prenom=Capitalized(prenom);

        System.out.println(noms+"("+noms.length()+")   "+prenom+"("+prenom.length()+")");
    }
}
