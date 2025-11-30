import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
public class DVD {
    private String titre;
    private char couleur;
    private GregorianCalendar dateSortir;
    /**
     * le contructeur de DVD 
     * @param titre le titre du DVD
     * @param couleur la couleur du DVD
     * @param dateSortir la date de sortie du DVD
     */
    public DVD(String titre, char couleur, GregorianCalendar dateSortir){
        this.titre=titre;
        this.couleur=couleur;
        this.dateSortir=dateSortir;
    }
    /**
     * le setter du titre
     * @param titre
     */
    public void setTitre(String titre){
        this.titre=titre;
    }
    /**
     * le setter de la couleur
     * @param couleur
     */
    public void setCouleur(char couleur){
        this.couleur=couleur;
    }
    /**
     * le setter de la date de sortie
     * @param datSortir
     */
    public void setDateSortir(GregorianCalendar dateSortir){
        this.dateSortir=dateSortir;
    }
    /**
     * les getters
     * 
     */
    public String getTitre(){ return this.titre;}
    public char getCouleur(){ return this.couleur;}
    public GregorianCalendar getDateSortir(){ return this.dateSortir;}

    public double prixDVD(){
        if(this.couleur =='R'){
            return 3;
        }else if(this.couleur == 'V'){
            return 2;
        }else{ return 0; }
    }

    public boolean isNouveaute(){
         /** Date du jour */
                Date today = new Date( );

                // Calcul de différence
                long diff = (today.getTime() - this.dateSortir.getTime().getTime())/(1000*60*60*24);

                if(diff < 90){
                    return true;
                }else{ return false; }

    }

    public String toString(){
        return "le DVD "+this.titre+" est sortie le "+(new SimpleDateFormat("dd/MM/yyyy").format(this.dateSortir.getTime()))+" et est étiqueté  "+this.couleur;
    }

    public static void main(String[] args) {
        
        // afiicher la date du jour
        LocalDate dateDuJour = LocalDate.now();
        System.out.println("Date du jour : " + dateDuJour);
        //aficher la date 10 Fervrier 2013
        GregorianCalendar date = new GregorianCalendar(2013, Calendar.FEBRUARY, 10);
        System.out.println("Date : " + (new SimpleDateFormat("dd MMMM yyyy").format(date.getTime())));
        DVD dvd = new DVD("la porte",'R',new GregorianCalendar(2006,02,05));

        System.out.println(dvd.toString()+" rouge");

        dvd.setTitre("la porte des secrets");
        System.out.println(dvd.toString()+" rouge");

        System.out.println("le DVD cout "+dvd.prixDVD());
        if(dvd.isNouveaute()){
            System.out.println("le DVD est nouveau");
        }else{
            System.out.println("le DVD n'est pas nouveau");
        }

    }

}
