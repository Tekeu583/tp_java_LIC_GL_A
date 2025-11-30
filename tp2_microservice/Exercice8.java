import java.util.Scanner;

public class Exercice8 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n1,n2,nb1,nb2,s1=0,s2=0;
        System.out.println("entrer deux nombres: ");
        nb1=sc.nextInt();
        nb2=sc.nextInt();
        n1=nb1;
        n2=nb2;
        sc.close();
        while (nb1>0) {
            s1+= nb1%10;
            nb1=nb1/10;
        }
        while (nb2>0) {
            s2+= nb2%10;
            nb2=nb2/10;
        }
        if(s1==s2){
            System.out.println(n1+" et "+n2+" sont amis");
        }else{
            System.out.println(n1+" et "+n2+" ne sont pas amis");
        }
    }
}
