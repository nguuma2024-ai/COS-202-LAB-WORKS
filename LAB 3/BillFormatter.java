//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 3.4

// A program to read and print price of items in a tabular form.
import java.util.Scanner;

public class BillFormatter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] items = new String[3];
        double[] prices = new double[3];
        double total = 0;

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter name of item " + (i + 1) + ": ");
            items[i] = scanner.nextLine();

            System.out.print("Enter price of item " + (i + 1) + ": ");
            prices[i] = scanner.nextDouble();
            scanner.nextLine(); // Clear buffer

            total += prices[i];
        }

        System.out.println("\n------------------------------");
        System.out.printf("%-18s %10s%n", "ITEM", "PRICE");
        System.out.println("------------------------------");

        for (int i = 0; i < 3; i++) {
            System.out.printf("%-18s %10.2f%n", items[i], prices[i]);
        }

        System.out.println("------------------------------");
        System.out.printf("%-18s %10.2f%n", "TOTAL", total);
        System.out.println("------------------------------");

        scanner.close();
    }
}
