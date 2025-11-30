/**
 * class Person qui determine l"IMC d'une personne
 */

public class Person {
    /**
     * les attributs
     * @nom nom de la personne
     * @age age de la personne
     * @poids poids de la personne
     * @taille taille de la personne
     */
    private String nom;
    private int age;
    private double poids;
    private double taille;
    /**
     * 
     * @param nom
     * @param age
     * @param taille
     * @param poids
     */
    public Person(String nom, int age, double taille, double poids){
        this.nom=nom;
        this.age=age;
        this.taille=taille;
        this.poids=poids;
    }
    /**
     * retourne l'indice de masse corporel d'une personne IMC= poids/taille*taille
     * la taille en metre et le poids en kg
     * @return 
     */
    public double determineIMC(){
        return this.poids/(this.taille*this.taille);
    }

    /**
     * returne True si l'age de Person est superieure a 18ans et fslse sinon
     * @return
     */
    public boolean isAdult(){
        return this.age>=18;
    }
    /**
     * retourne la signification e l'imc maigreur si <18.5, normal si imc compris entre 18.5 et 24.9 
     * surpoids si imc compris entre 25 et 29.9 et obesite si imc superieur ou egal a 30
     * @return
     */
    public String SignificationIMC(){
        double imc = this.determineIMC();
        if (imc < 18.5) {
            return "Maigreur";
        } else if (imc >= 18.5 && imc <= 24.9) {
            return "normal";
        } else if (imc >= 25 && imc <= 29.9) {
            return "surpoids";
        } else {
            return "obesite";
        }
    }

    /** retourne la description textuelle de l'objet
     * @return
     */
    public String toString(){
        return "\n nom: "+this.nom+"\n age: "+this.age+"\n taille: "+this.taille+"\n poids: "+this.poids+"\n etat: "+this.SignificationIMC();
    }

    public static void main(String[] args) {
        Person p= new Person("tekeu",16,1.68,70);
        System.out.println(" \n"+p.toString());

    }
}
