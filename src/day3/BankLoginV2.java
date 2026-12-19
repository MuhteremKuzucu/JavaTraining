package day3;

import java.util.Scanner;

public class BankLoginV2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int kundenNummer;
        String passwort;

        System.out.print("Bitte geben Sie Ihre Kundennummer ein: ");
        kundenNummer = input.nextInt();
        input.nextLine(); 
        
        

        if (kundenNummer != 123456) {
            System.out.println("Login fehlgeschlagen.");

            
        }  else {
            for (int versuch = 1; versuch <= 3; versuch++) {

             System.out.print("Bitte geben Sie Ihr Passwort ein: ");
             passwort = input.nextLine();

                if (passwort.equals("4321")) {
                    System.out.println("Login erfolgreich! Willkommen bei Ihrer Bank.");
                    break;
                } else {
                    System.out.println("Falsches Passwort. Versuch " + (3 - versuch));

                    if (versuch == 3) {
                        System.out.println("Zu viele fehlgeschlagene Versuche. Ihr Konto ist gesperrt.");
                    }
                }

            }
            
        }

        input.close();
    }
    
}
