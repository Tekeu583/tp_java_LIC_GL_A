class Location {
    private String nom;
    private char categorie;
    private double nbkim;
    private int nbjour;

    public Location(String nom, char categorie, double nbkim, int nbjour){
        this.nom=nom;
        this.categorie=categorie;
        this.nbkim=nbkim;
        this.nbjour=nbjour;
    }
    // public Location(String nom, char categorie, double nbkim=0, int nbjour=0){
    //     this.nom=nom;
    //     this.categorie=categorie;
    //     this.nbkim=nbkim;
    //     this.nbjour=nbjour;
    // }
    // les getters
    public String getNom(){return this.nom;}
    public char getCategorie(){return this.categorie;}
    public double getNbkim(){return this.nbkim;}
    public int getNbjour(){ return this.nbjour;}

    // les setters

    public void setNom(String nom){
        this.nom=nom;
    }

    public void setCategorie(char categorie){
        this.categorie=categorie;
    }
    public void setNbkim(double nbkim){
        this.nbkim=nbkim;
    }
    public void setNbjour(int nbjour){
        this.nbjour=nbjour;
    }

    public double montantJour(){
        if(this.categorie == 'e' || this.categorie == 'E'){
            return 30.0;
        }
        else if(this.categorie == 'c' || this.categorie == 'C'){
            return 50.0;
        }
        else if(this.categorie == 'l' || this.categorie == 'L'){
            return 75.0;
        }
        // default value if the category is not recognized
        return 0.0;
    }

    public double montantLocation(){
        return this.nbjour*this.montantJour();
    }
    public double KmSuplemantaire(){
        if(this.nbjour==1 && this.nbkim>100){
            return this.nbkim-100;
        }else if(this.nbjour ==7 && this.nbkim >1000){
            return this.nbkim-1000;
        }else if(this.nbjour ==10 && this.nbkim >1300){
            return this.nbkim-1300;
        }else if(this.nbjour ==30 && this.nbkim >5000){
            return this.nbkim-5000;
        }else{ return 0;}
    }
    public double pxKmSuplemantaire(){
        return this.KmSuplemantaire()*0.5;
    }

    public double mtTotal(){
        return this.pxKmSuplemantaire() + this.montantLocation();
    }

}

public class TestLocation {

    public static void main(String[] args) {
        Location loc =new Location("tekeu", 'E', 5000, 10);

        System.out.println("\n"+loc.mtTotal());

    }
}
