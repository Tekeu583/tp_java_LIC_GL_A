import java.util.Scanner;
public class Tarifi{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int qte,montant=0;

        System.out.print("entrer la quantiter: ");
        qte=sc.nextInt();
        sc.close();
        if(qte< 10){
            montant=qte*150;
        }else if(qte>=10 && qte < 49){
            montant=qte*135;
        }else if(qte>=50){
            montant=qte*110;
        }
        System.out.println("Le montant total: "+montant);
    }
}