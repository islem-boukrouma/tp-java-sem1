import java.util.Scanner;
public class ex5 {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
        System.out.println("donner un mois entre 1 et 12");
        int mois=sc.nextInt();
        while (mois<1||mois>12) {
            System.out.println("donner un mois entre 1 et 12");
           mois=sc.nextInt();
        }
        System.out.println("entrer une années");
        int années=sc.nextInt();
        int jours=0;
        switch (mois) {
            case 1: case 3: case 5: case 7: case 8: case 12: case 10:
            jours=31;
            break;
            case 4: case 6: case 9: case 11:
            jours=30;
            break;
            case 2:
            if ((années % 4==0)&&(années % 100!=0) ||(années % 400==0)){
                jours=29; 
            }
            else{
             jours=28;
            }
            break;
        }
        System.out.println("en" +années+ "le mois numéro" +mois+ "a" +jours);
    }
}
