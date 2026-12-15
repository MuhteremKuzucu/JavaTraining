package day2;

import java.util.Scanner;

public class Konsol {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

      int a,b;
      System.out.print("A sayıyı giriniz: ");
      a = input.nextInt();
      System.out.print("B sayıyı giriniz: ");
      b = input.nextInt();
      System.out.println("Girdiğiniz sayılar: " + a + " ve " + b);

      double c;
      System.out.print("Double turunde sayı giriniz: ");
      c = input.nextDouble();
      System.out.println("Girdiğiniz sayı: " + c);

      String str;
      str = input.nextLine(); // Dummy read to consume the leftover newline
      System.out.print("Bir string giriniz: ");
      str = input.nextLine();
      System.out.println("Girdiğiniz string: " + str);
      
      input.close();
    }
}
