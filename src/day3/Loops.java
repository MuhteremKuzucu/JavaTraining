package day3;

import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // For loop
        for (int i = 0; i < 10; i++) {
            if (i == 4 || i == 9) {
                System.out.println("Skipping iteration for i = " + i);
                continue; // This will skip the rest of the loop body when i equals 4 or 9
            }
            System.out.println("i = " + i);
        }

        // While loop
        int j = 0;
        while (j < 10) {
            System.out.println(j);
            j++;
        }

        // Do-while loop
        int k = 0;
        do {
            System.out.println(k);
            k++;
        } while (k < 10);

        int sayi;

        while (true) {
            System.out.println("Bitte geben Sie eine Zahl ein");
            sayi = scanner.nextInt();
            if (sayi == 0) {
                System.out.println("Sie haben die Zahl 0 eingegeben. Das Programm wird beendet.");
                break; // This will break the loop if the user enters 0
            } else {
                System.out.println("Sie haben die Zahl " + sayi + " eingegeben.");
            }
            break; // This will break the loop after the first iteration
        }

        scanner.close();
    }
}
