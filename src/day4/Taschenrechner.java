package day4;

import java.util.Scanner;

public class Taschenrechner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bitte geben Sie die erste Zahl ein: ");
        double a = scanner.nextDouble();
        System.out.print("Bitte geben Sie die zweite Zahl ein: ");
        double b = scanner.nextDouble();
        int auswahl;
        System.out.println("Wählen Sie eine Operation:");
        System.out.println("1: Addition");
        System.out.println("2: Subtraktion");
        System.out.println("3: Multiplikation");
        System.out.println("4: Division");
        auswahl = scanner.nextInt();

        switch (auswahl) {
            case 1:
                System.out.println("Addition: " + (a + b));
                break;
            case 2:
                System.out.println("Subtraktion: " + (a - b));
                break;
            case 3:
                System.out.println("Multiplikation: " + (a * b));
                break;
            case 4:
                if (b == 0) {
                    System.out.println("Fehler: Division durch Null ist nicht erlaubt.");
                } else {
                    System.out.println("Division: " + (a / b));
                }
                break;
            default:
                System.out.println("Ungültige Auswahl");
        }

        scanner.close();
    }
}
