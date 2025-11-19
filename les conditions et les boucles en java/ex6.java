import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nombreLignes;
        do {
            System.out.print("Entrez le nombre de lignes (strictement supérieur à 0) : ");
            nombreLignes = scanner.nextInt();

            if (nombreLignes <= 0) {
                System.out.println(" le nombre doit être strictement supérieur à zéro !");
            }
        } while (nombreLignes <= 0);
        for (int i = 1; i <= nombreLignes; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); 
        }
        scanner.close();
    }
}