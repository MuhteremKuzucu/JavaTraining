package day3;

import java.util.Scanner;

public class Sparplan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double startkapital;
        double monatlicheeinzahlung;
        int laufzeit;
        double gesamteinzahlung;

        System.out.print("Bitte geben Sie das Startkapital ein: ");
        startkapital = input.nextDouble();

        System.out.print("Bitte geben Sie die monatliche Einzahlung ein: ");
        monatlicheeinzahlung = input.nextDouble();

        System.out.print("Bitte geben Sie die Laufzeit in Monaten ein: ");
        laufzeit = input.nextInt();

        for (int monat = 1; monat <= laufzeit; monat++) {
            startkapital += monatlicheeinzahlung;
            System.out.println("Monat " + monat + ": Kapital = " + startkapital);
    
        }

        gesamteinzahlung = monatlicheeinzahlung * laufzeit;

        System.out.println("Gesamteinzahlung: " + gesamteinzahlung + " Euro");
        System.out.println("Endkapital: " + startkapital + " Euro");

        input.close();
    }
}
