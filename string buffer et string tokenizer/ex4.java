import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez une chaîne (<= 30 caractères) : ");
        String input = sc.nextLine();

        if (input.length() > 30) {
            System.out.println(" la chaîne dépasse 30 caractères.");
            sc.close();
            return;
        }

        String encoded = caesarShift3(input);
        System.out.println("Chaîne codée : " + encoded);
        sc.close();
    }
    private static String caesarShift3(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (char ch : s.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                // a..z
                char c = (char) ('a' + (ch - 'a' + 3) % 26);
                sb.append(c);
            } else if (ch >= 'A' && ch <= 'Z') {
                // A..Z
                char c = (char) ('A' + (ch - 'A' + 3) % 26);
                sb.append(c);
            } else {
           
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}