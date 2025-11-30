import java.util.Scanner;
public class Somme{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a,b,som,diff;
        float qte;
        System.out.println("entrer deux nombre: ");

        a= sc.nextInt();
        b= sc.nextInt();

        som= a+b;
        diff= a-b;
        qte= a/b;

        sc.close();

        System.out.println("la somme: "+som+ "\n la difference :"+diff+"\n le quotient: "+qte);

    }
}