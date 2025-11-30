class Nombre {
    private int nb;

    public Nombre(int n){
        this.nb=n;
    }

    public int getNombre(){
        return this.nb;
    }
    public boolean estPremier(){
        int n=this.getNombre(),cpt=0;
        for(int i=1; i<n;i++){
            if(n%i==0){
                cpt+=1;
            }
        }
        if (cpt>2) {
            return false;
        }else{
            return true;
        }
    }
    public int nombreDiviseur(){
        int n=this.getNombre(), cpt=0;
        for(int i=1; i<n;i++){
            if(n%i==0){
                cpt+=1;
            }
        }
        return cpt;
    }
    public boolean estParfait(){
        int n=this.getNombre(),som=0;
        for (int i=1;i<n;i++){
            if(n%i==0){
                som+=1;
            }
        }
        if( som == n){
            return true;
        }else{
            return false;
        }
    }
    public boolean estAmis(int n){
        int s1=0,s2=0,nb=this.getNombre();
        while (n>0) {
            s2+=n%10;
            n=n/10;
        }
        while (nb>0) {
            s1+=nb%10;
            nb=nb/10;
        }

        if(s1==s2){
            return true;
        }else{
            return false;
        }
        
    }

}

public class TestNombre {
    public static void main(String[] args) {
        Nombre n= new Nombre(17);
        Nombre n2= new Nombre(23678);

        if(n.estPremier()){
            System.out.println("\nle nombre: "+n+" est un nombre premier");
        }else{
            System.out.println("le nombre: "+n+" n'est pas un nombre premier");
        }
        System.out.println("le nombre: "+n+" a "+n.nombreDiviseur()+" de diviseurs");
        if(n2.estParfait()){
            System.out.println("le nombre: "+n+" est un nombre parfait");
        }else{
            System.out.println("le nombre: "+n+" n'est pas un nombre parfait");
        }
        if(n2.estAmis(56)){
            System.out.println("le nombre: "+n+" est un nombre parfait");
        }else{
            System.out.println("le nombre: "+n+" n'est pas un nombre parfait");
        }

    }
    
}
