package day2;

import java.util.Scanner;

public class GeldAbheben {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double kontostand = 2500.0; 
        double abhebungsbetrag;

        System.out.print("Bitte geben Sie den Abhebungsbetrag ein: ");
        abhebungsbetrag = input.nextDouble();

        if (abhebungsbetrag <= 0) {
            
            System.out.println("Abhebung fehlgeschlagen! Der Abhebungsbetrag muss größer als 0 sein.");
            
        } else if (abhebungsbetrag > kontostand) {
            System.out.println("Abhebung fehlgeschlagen! Nicht genügend Guthaben.");
        } else {
            kontostand -= abhebungsbetrag;
            System.out.println("Abhebung erfolgreich! Neuer Kontostand: " + kontostand + " Euro");
        }


        input.close();
    }
    
}
