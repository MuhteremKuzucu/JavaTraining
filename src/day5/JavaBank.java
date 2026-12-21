package day5;

import java.util.Scanner;

public class JavaBank {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int kundenNummer;
        String passwort;
        boolean loginErfolgreich = false;
        double kontostand = 2500.0;
        int auswahl;
        double einzahlungsbetrag;
        double abhebungsbetrag;
        double startkapital = kontostand;
        double monatlicheEinzahlung;
        int laufzeit;
        double gesamteinzahlung;

        System.out.print("Bitte geben Sie Ihre Kundennummer ein: ");
        kundenNummer = input.nextInt();
        input.nextLine();

        if (kundenNummer != 123456) {
            System.out.println("Login fehlgeschlagen.");

        } else {
            for (int versuch = 1; versuch <= 3; versuch++) {

                System.out.print("Bitte geben Sie Ihr Passwort ein: ");
                passwort = input.nextLine();

                if (passwort.equals("4321")) {
                    System.out.println("Login erfolgreich! Willkommen bei Ihrer Bank.");
                    loginErfolgreich = true;
                    break;
                } else {
                    System.out.println("Falsches Passwort. Versuch " + (3 - versuch));

                    if (versuch == 3) {
                        System.out.println("Zu viele fehlgeschlagene Versuche. Ihr Konto ist gesperrt.");
                    }
                }

            }

        }

        if (loginErfolgreich) {

            do {
                System.out.println("1. Kontostand anzeigen");
                System.out.println("2. Geld einzahlen");
                System.out.println("3. Geld abheben");
                System.out.println("4. Sparplan berechnen");
                System.out.println("5. Beenden");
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
                    System.out.print("Bitte geben Sie die monatliche Einzahlung ein: ");
                    monatlicheEinzahlung = input.nextDouble();

                    System.out.print("Bitte geben Sie die Laufzeit in Monaten ein: ");
                    laufzeit = input.nextInt();

                    if (monatlicheEinzahlung > 0 && laufzeit > 0) {

                        for (int monat = 1; monat <= laufzeit; monat++) {
                            startkapital += monatlicheEinzahlung;
                            System.out.println("Monat " + monat + ": " + startkapital + " Euro");
                        }

                        gesamteinzahlung = monatlicheEinzahlung * laufzeit;

                        System.out.println("Gesamteinzahlung: " + gesamteinzahlung + " Euro");
                        System.out.println("Endkapital: " + startkapital + " Euro");

                    } else {
                        System.out.println("Ungültige Eingabe.");
                    }
                } else if (auswahl == 5) {
                    System.out.println("Vielen Dank für Ihren Besuch!");
                } else {
                    System.out.println("Ungültige Auswahl. Bitte versuchen Sie es erneut.");
                }
            } while (auswahl != 5);

        }

        input.close();
    }
}
