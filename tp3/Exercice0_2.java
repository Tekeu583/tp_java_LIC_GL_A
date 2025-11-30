
public class Exercice0_2{
    public static void main(String[] args){
        int n1,n2,n3,i=1;

        n1=(int)(Math.random()*1001);
        n2=(int)(Math.random()*1001);
        n3=(int)(Math.random()*1001);
        System.out.println(n1+", "+n2+" ,"+n3);
        while (n1%2 !=0 || (n2%2==0 || n3%2 ==0)) {
            i++;
            n1=(int)(Math.random()*1001);
            n2=(int)(Math.random()*1001);
            n3=(int)(Math.random()*1001);
            System.out.println(n1+", "+n2+" ,"+n3);
            
        }
        
        System.out.print("resultats  trouvé en "+i+" coups ");
    }

}