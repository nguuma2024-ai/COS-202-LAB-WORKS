//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 5.4

// A program to Read a number and print its table .
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number for its multiplication table: ");
        int num = scanner.nextInt();

        System.out.println("\nMultiplication Table for " + num);
        System.out.println("-------------------------");
        for (int i = 1; i <= 12; i++) {
            System.out.printf("%2d x %2d = %4d%n", num, i, (num * i));
        }

        scanner.close();
    }
}
