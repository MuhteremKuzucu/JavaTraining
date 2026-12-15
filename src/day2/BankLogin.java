package day2;

import java.util.Scanner;

public class BankLogin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int kundenNummer;
        String passwort;
        boolean istAktiv = true;

        System.out.print("Bitte geben Sie Ihre Kundennummer ein: ");
        kundenNummer = input.nextInt();
        input.nextLine(); 
        System.out.print("Bitte geben Sie Ihr Passwort ein: ");
        passwort = input.nextLine();

        if (kundenNummer != 123456 || !passwort.equals("4321")) {
            
            System.out.println("Ungültige Zugangsdaten.");
            
        } else if (kundenNummer == 123456 && passwort.equals("4321") && !istAktiv) {
            System.out.println("Ihr Konto ist gesperrt.");
        } else {
            System.out.println("Login erfolgreich! Willkommen bei Ihrer Bank.");
        }
        
    

        input.close();
    }               
}
