public class Exercice1 {
    public static void main(String[] args) {
        
        int tabInt[] = new int[10],tabImpair[] = new int[10],tabPair[] = new int[10];
        for(int i=0;i<10;i++){
            tabInt[i]=(int)(Math.random()*101);
        }
        int som,max,min,prod;
        max=tabInt[0];
        min=tabInt[0];
        prod=1;
        som=0;

        for(int i=0;i<10;i++){
            som+=tabInt[i];
            prod*=tabInt[i];
            if(min>tabInt[i]){
                min=tabInt[i];
            }
            if ((max<tabInt[i])) {
                max=tabInt[i];
            }
            if (tabInt[i]%2==0) {
                tabPair[i]=tabInt[i];
            }
            if (tabInt[i]%2 !=0) {
                tabImpair[i]=tabInt[i];
            }
        }
        System.out.println("\nle max est: "+max+" \nle min est "+min+" \nla somme est "+som+" \nle produit est "+prod);
        for(int i=0;i<10;i++){
            System.out.print(tabInt[i] +" ");
        }
        System.out.println("\ntableau impair");
        for(int i=0;i<10;i++){
            System.out.print(tabImpair[i]+" ");
        }
        System.out.println("\ntableau pair");
        for(int i=0;i<10;i++){
            System.out.print(tabPair[i]+" ");
        }
    }
}
