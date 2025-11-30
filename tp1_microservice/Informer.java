import java.util.Scanner;
public class Informer{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int dec=0, num;
        
        System.out.println("votre numero de departement:");
        do{
            num=sc.nextInt();
            if(num <1 || num > 99){
                System.out.println("le numero du departement doit etre compris entre 1 et 99 ");
            }
        }while( num <1 || num > 99);
        

        // List<Int> ages= new Array();

        sc.close();
        int [] depart={5,77,78,91,92,93,94};

        for (int i=0; i< depart.length; i++){
            if(num==depart[i]){
                dec++;
            }
        }

        if(dec<1){
            System.out.println("vous ne faites pas partie de l'ile de France !");
        }else{
            System.out.println("vous etes de l'ile de France du departement "+num);
        }

    }
}