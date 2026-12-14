package day1;

public class KundenInfo {
    public static void main(String[] args) {
        String kundenName = "Max Müller";
        System.out.println("Kundenname: " + kundenName);

        int kundenNummer = 123456;
        System.out.println("Kundennummer: " + kundenNummer);

        double kontostand = 2500.75;
        System.out.println("Kontostand: " + kontostand + " Euro");
        kontostand += 500.00; 
        System.out.println("Aktualisierter Kontostand: " + kontostand + " Euro");

        boolean istAktiv = true;
        System.out.println("Ist aktiv: " + istAktiv);
        istAktiv = false;
        System.out.println("Ist aktiv: " + istAktiv);

        char kundenKategorie = 'A';
        System.out.println("Kundenkategorie: " + kundenKategorie);
        kundenKategorie = 'B';
        System.out.println("Neue Kundenkategorie: " + kundenKategorie);
    }
}
