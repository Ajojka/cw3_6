import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner skaner = new Scanner(System.in);
        String tekst = "";

        while (tekst.length() < 10) {
            System.out.println("Wpisz linię tekstu (min. 10 znaków):");
            tekst = skaner.nextLine();
            if (tekst.length() < 10) {
                System.out.println("Za krótki tekst! Spróbuj ponownie.");
            }
        }

        System.out.println("\nLiczba znaków: " + tekst.length());

        String odwrocony = new StringBuilder(tekst).reverse().toString();
        System.out.println("Tekst odwrócony: " + odwrocony);

        String normalny = tekst.replace(" ", "").toLowerCase();
        String normalnyOdwrocony = new StringBuilder(normalny).reverse().toString();

        if (normalny.equals(normalnyOdwrocony)) {
            System.out.println("To JEST palindrom.");
        } else {
            System.out.println("To NIE jest palindrom.");
        }
    }
}