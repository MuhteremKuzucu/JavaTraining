package day2;

import java.util.Scanner;

public class KundenEingabe {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

      String kundeName;
      int kundenNummer;
      int alter;
      double kontostand;

      System.out.print("Bitte geben Sie Ihren Namen ein: ");
      kundeName = input.nextLine();
      System.out.print("Bitte geben Sie Ihre Kundennummer ein: ");
      kundenNummer = input.nextInt();
      System.out.print("Bitte geben Sie Ihr Alter ein: ");
      alter = input.nextInt();
      System.out.print("Bitte geben Sie Ihren Kontostand ein: ");
      kontostand = input.nextDouble();

      System.out.println("Ihre Eingaben:");
      System.out.println("Kundenname: " + kundeName);
      System.out.println("Kundennummer: " + kundenNummer);
      System.out.println("Alter: " + alter);
      System.out.println("Kontostand: " + kontostand + " Euro");

      input.close();
    }        
}
