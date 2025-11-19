import java.util.Scanner;

public class Ex6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier : ");
        int nombre = sc.nextInt();

        
        String chaine = String.valueOf(nombre);

        System.out.println("L'entier converti en chaîne est : \"" + chaine + "\"");

        sc.close();
    }
}
