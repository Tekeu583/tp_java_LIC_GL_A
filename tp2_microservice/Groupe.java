import java.util.Scanner;
public class Groupe{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String verbe,infinitif;
        System.out.println("entrer un verbe: \n");
        verbe=sc.nextLine();
        sc.close();
        infinitif=verbe.substring(verbe.length()-4,verbe.length());
        if(infinitif.equals("oire")){
            System.out.println(verbe+" est un verbe du 3eme groupe: ");
        }else{
            infinitif=infinitif.substring(1,infinitif.length());
            if(infinitif.equals("oir")){
                System.out.println(verbe+" est un verbe du 3eme groupe : ");
            }else{
                infinitif=infinitif.substring(1,infinitif.length());
                System.out.println(infinitif);
                if(infinitif.equals("ir")){
                    System.out.println(verbe+" est un verbe du 2eme groupe: " );
                }else if(infinitif.equals("er")){
                    System.out.println(verbe+" est un verbe du 1eme groupe: ");
                }
            }

        }
    }
}