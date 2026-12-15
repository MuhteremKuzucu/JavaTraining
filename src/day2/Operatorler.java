package day2;

public class Operatorler {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Aritmetik Operatörler
        System.out.println("Toplama: " + (a + b));
        System.out.println("Çıkarma: " + (a - b));
        System.out.println("Çarpma: " + (a * b));
        System.out.println("Bölme: " + (a / b));
        System.out.println("Modül: " + (a % b));

        // Karşılaştırma Operatörleri
        System.out.println("Eşit mi? " + (a == b));
        System.out.println("Farklı mı? " + (a != b));
        System.out.println("Büyük mü? " + (a > b));
        System.out.println("Küçük mü? " + (a < b));
        System.out.println("Büyük veya eşit mi? " + (a >= b));
        System.out.println("Küçük veya eşit mi? " + (a <= b));

        // Mantıksal Operatörler
        int x=10;
        int y=20;
        int w=5;
        int z=50;

        boolean kosul1= x<y;
        boolean kosul2= w<z;
        boolean sonuc= (kosul1 && kosul2);
        System.out.println("Sonuç: " + sonuc);


    }
}
