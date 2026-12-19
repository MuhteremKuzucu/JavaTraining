package day3;

import java.util.Scanner;

public class Geldautomat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double kontostand = 2500.0;
        int auswahl;
        double einzahlungsbetrag;
        double abhebungsbetrag;

        System.out.println("Willkommen bei JavaBank!");

        do {
            System.out.println("1. Kontostand anzeigen");
            System.out.println("2. Geld einzahlen");
            System.out.println("3. Geld abheben");
            System.out.println("4. Beenden");
            System.out.print("Bitte wählen Sie eine Option: ");
            auswahl = input.nextInt();

            if (auswahl == 1) {
                System.out.println("Ihr Kontostand: " + kontostand + " Euro");
            } else if (auswahl == 2) {
                System.out.print("Bitte geben Sie den Einzahlungsbetrag ein: ");
                einzahlungsbetrag = input.nextDouble();
                if (einzahlungsbetrag > 0) {
                    kontostand += einzahlungsbetrag;
                    System.out.println("Einzahlung erfolgreich! Neuer Kontostand: " + kontostand + " Euro");
                } else {
                    System.out.println("Ungültiger Betrag. Bitte geben Sie einen positiven Betrag ein.");
                }
            } else if (auswahl == 3) {
                System.out.print("Bitte geben Sie den Abhebungsbetrag ein: ");
                abhebungsbetrag = input.nextDouble();

                if (abhebungsbetrag <= 0) {
                    System.out.println("Ungültiger Betrag. Bitte geben Sie einen positiven Betrag ein.");
                } else if (abhebungsbetrag > kontostand) {
                    System.out.println("Abhebung fehlgeschlagen. Nicht genügend Guthaben.");

                } else {
                    kontostand -= abhebungsbetrag;
                    System.out.println("Abhebung erfolgreich! Neuer Kontostand: " + kontostand + " Euro");
                }
            } else if (auswahl == 4) {
                System.out.println("Vielen Dank für Ihren Besuch!");
            } else {
                System.out.println("Ungültige Auswahl. Bitte versuchen Sie es erneut.");
            }
        } while (auswahl != 4);

        input.close();
    }

}
