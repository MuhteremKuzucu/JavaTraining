package day1;

public class Kontostand {
    public static void main(String[] args) {
        double kontostand = 1000.0;
        
        double einzahlung = 350.0;
        
        double auszahlung = 200.0;

        System.out.println("Anfangskontostand: " + kontostand + " Euro");

        kontostand += einzahlung;
        System.out.println("Nach Einzahlung: " + kontostand + " Euro");

        kontostand -= auszahlung;
        System.out.println("Nach Auszahlung: " + kontostand + " Euro");
    }
}
