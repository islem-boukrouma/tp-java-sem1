import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un texte : ");
        String texte = sc.nextLine();
        int compteurMajuscules = 0;
        for (int i = 0; i < texte.length(); i++) {
            char c = texte.charAt(i);
            if (Character.isUpperCase(c)) {
                compteurMajuscules++;
            }
        }

        System.out.println("Nombre de lettres majuscules : " + compteurMajuscules);

        sc.close();
    }
}

