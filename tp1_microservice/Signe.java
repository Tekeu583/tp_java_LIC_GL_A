import java.util.Scanner;
public class Signe{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        double a,b;

        System.out.print("Entrer deux nombre: ");
        a=sc.nextDouble();
        b=sc.nextDouble();
        sc.close();
        if((a<0 && b <0) || ( a>0 && b>0)){
            System.out.println("le produit est positif");

        }else{
            System.out.println("le produit est negatif");
        }
    }
}