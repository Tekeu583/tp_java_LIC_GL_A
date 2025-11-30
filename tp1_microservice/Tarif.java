import java.util.Scanner;

public class Tarif{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int age;

        System.out.println("votre age :");
        age=sc.nextInt();
        sc.close();
        if(age <26 || age> 60){
            System.out.println("Vous avez droit a une reduction");
        }else{
            System.out.println("vous n'avez pas droit au reduction");
        }

        
    }
}